package com.shioh.sengoku.screen;

import com.shioh.sengoku.init.TansuBlockReg;
import com.shioh.sengoku.registry.ModMenuTypes;
import com.shioh.sengoku.util.ModAttachments;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Bounty board menu. Slots: 0 = input, 1 = output, 2..28 = player inventory, 29..37 = hotbar.
 *
 * Flow per bounty:  AVAILABLE --(click poster, take map from output)--> ACCEPTED
 *                   ACCEPTED  --(put proof item in input, take reward from output)--> COMPLETED
 */
public class BountyBoardMenu extends AbstractContainerMenu {
    public static final int INPUT_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    private static final int PLAYER_START = 2;
    private static final int HOTBAR_START = 29;
    private static final int PLAYER_END = 38;

    // ContainerData layout (synced server -> client)
    private static final int ACCEPTED_BASE = 0;   // 0..2
    private static final int COMPLETED_BASE = 3;  // 3..5
    private static final int SELECTED = 6;        // selected bounty + 1 (0 = none)
    private static final int SEARCHING = 7;       // 1 while a map is being made
    private static final int MINOR_STATE = 8;     // 0 none, 1 offer, 2 active
    private static final int MINOR_NAME = 9;
    private static final int MINOR_TITLE = 10;
    private static final int MINOR_TIER = 11;
    private static final int DONE_COUNT = 12;
    private static final int DONE_BASE = 13;      // 13..22, one per finished minor bounty
    private static final int MAX_DONE = 10;
    private static final int MINOR_TYPE = DONE_BASE + MAX_DONE;
    private static final int DATA_COUNT = MINOR_TYPE + 1;

    public int minorType() { return this.data.get(MINOR_TYPE); }
    public int doneType(int i) { return this.data.get(DONE_BASE + i) / 10000; }

    public int doneCount() { return this.data.get(DONE_COUNT); }
    public int doneName(int i) { return this.data.get(DONE_BASE + i) / 100 % 100; }
    public int doneTitle(int i) { return this.data.get(DONE_BASE + i) % 100; }
    public int minorReward() { return MINOR_REWARD[net.minecraft.util.Mth.clamp(this.minorTier(), 0, 3)]; }

    public static final int MINOR_PAGE = 3;       // after the mainline bounties, also its button id
    public static final int ABANDON_BUTTON = 4;
    private String boardKey = "";

    public void setBoard(String key) {
        this.boardKey = key;
        this.syncMinor();
    }

    public int minorState() { return this.data.get(MINOR_STATE); }
    public int minorName() { return this.data.get(MINOR_NAME); }
    public int minorTitle() { return this.data.get(MINOR_TITLE); }
    public int minorTier() { return this.data.get(MINOR_TIER); }

    /** The active target if there is one, otherwise this board's offer. Server only. */
    private com.shioh.sengoku.bounty.BountyTarget minorTarget(net.minecraft.server.level.ServerPlayer sp) {
        var log = com.shioh.sengoku.bounty.BountyLog.get(sp);
        if (log.active().isPresent()) return log.active().get().target();
        var slot = log.boards().get(this.boardKey);
        return slot == null ? null : slot.offer().orElse(null);
    }

    private void syncMinor() {
        if (!(this.player instanceof net.minecraft.server.level.ServerPlayer sp)) return;
        var target = this.minorTarget(sp);
        boolean active = com.shioh.sengoku.bounty.BountyLog.get(sp).active().isPresent();
        var done = com.shioh.sengoku.bounty.BountyLog.get(sp).completed();
        int count = Math.min(done.size(), MAX_DONE);
        this.data.set(DONE_COUNT, count);
        for (int i = 0; i < count; i++) {
            this.data.set(DONE_BASE + i, done.get(i).type() * 10000 + done.get(i).name() * 100 + done.get(i).title());
        }
        this.data.set(MINOR_STATE, target == null ? 0 : active ? 2 : 1);
        if (target != null) {
            this.data.set(MINOR_NAME, target.name());
            this.data.set(MINOR_TITLE, target.title());
            this.data.set(MINOR_TIER, target.tier());
            this.data.set(MINOR_TYPE, target.type());
        }
    }

    private ItemStack minorBook() {
        if (!(this.player instanceof net.minecraft.server.level.ServerPlayer sp)) return ItemStack.EMPTY;
        var target = this.minorTarget(sp);
        if (target == null) return ItemStack.EMPTY;
        var lead = com.shioh.sengoku.bounty.BountyLog.get(sp).active()
                .map(a -> a.lead())
                .orElseGet(() -> com.shioh.sengoku.bounty.BountyLead.roll(sp.serverLevel(), target));
        return lead.book(target);
    }
    private static final int SEARCH_DELAY_TICKS = 3; // lets the client hear about it first

    private long searchAtTick;
    private ItemStack foundMap = ItemStack.EMPTY;

    /** Proof item = a Wrapped Severed Head. A bounty only accepts the head whose owner name matches its own. */
    /** Owner name stored on a wrapped severed head, or null if the stack isn't one. */
    public static String headOwner(ItemStack stack) {
        if (!stack.is(com.shioh.sengoku.init.BountyItemReg.WRAPPED_SEVERED_HEAD)) return null;
        com.shioh.sengoku.item.SeveredHeadData d = stack.get(com.shioh.sengoku.registry.ModDataComponents.SEVERED_HEAD);
        return d == null ? null : d.owner();
    }

    /** 0 = generic texture, 1..n = position of the head's owner in BOUNTIES (drives the item model overrides). */
    public static float headTextureIndex(ItemStack stack) {
        return textureIndexForOwner(headOwner(stack));
    }

    public static int textureIndexForOwner(String owner) {
        if (owner == null) return 0;
        for (int i = 0; i < BOUNTIES.size(); i++) {
            if (BOUNTIES.get(i).owner().equals(owner)) return i + 1;
        }
        return 0;
    }

    /** map = what the output gives when the poster is clicked, reward = what the proof item gets you. */
    public record Bounty(String owner, ItemStack map, ItemStack reward, TagKey<Structure> structure) {}

    private static TagKey<Structure> structureTag(String path) {
        return TagKey.create(Registries.STRUCTURE, ResourceLocation.fromNamespaceAndPath("sengoku", path));
    }

    // Index = page, left to right (matches the poster order in bounties.png).
    // Bounty owner must match the owner name on the target's severed head.
    public static final List<Bounty> BOUNTIES = List.of(
            new Bounty("Iron Monger", new ItemStack(Items.MAP), new ItemStack(Items.EMERALD, 32), structureTag("has_iron_monger")),
            new Bounty("Bandit Chief", new ItemStack(Items.MAP), new ItemStack(Items.EMERALD, 64), structureTag("has_bandit_chief")),
            new Bounty("Gashadokuro", new ItemStack(Items.MAP), new ItemStack(Items.EMERALD, 64), null) // null = desert map
    );

    private final ContainerLevelAccess access;
    private final Player player;
    private final ContainerData data = new SimpleContainerData(DATA_COUNT);
    private final Container input = new SimpleContainer(1) {
        @Override
        public void setChanged() {
            super.setChanged();
            BountyBoardMenu.this.slotsChanged(this);
        }
    };
    private final Container output = new SimpleContainer(1);
    // One generated map per bounty per opening of the board (so re-clicking a poster doesn't create a new map each time)
    private final ItemStack[] generatedMaps = new ItemStack[BOUNTIES.size()];

    // Client-side constructor (MenuType supplier)
    public BountyBoardMenu(int id, Inventory playerInventory) {
        this(id, playerInventory, ContainerLevelAccess.NULL);
    }

    // Server-side constructor
    public BountyBoardMenu(int id, Inventory playerInventory, ContainerLevelAccess access) {
        super(ModMenuTypes.BOUNTY_BOARD, id);
        this.access = access;
        this.player = playerInventory.player;

        if (!this.player.level().isClientSide) {
            int accepted = this.player.getAttachedOrElse(ModAttachments.ACCEPTED_BOUNTIES, 0);
            int completed = this.player.getAttachedOrElse(ModAttachments.COMPLETED_BOUNTIES, 0);
            for (int i = 0; i < 3; i++) {
                this.data.set(ACCEPTED_BASE + i, (accepted >> i) & 1);
                this.data.set(COMPLETED_BASE + i, (completed >> i) & 1);
            }
        }
        this.addDataSlots(this.data);

        // Input slot (middle left): proof item only
        this.addSlot(new Slot(this.input, 0, 81, 110) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return BountyBoardMenu.this.acceptsHead(stack);
            }
        });

        // Output slot (middle right): map or reward
        this.addSlot(new Slot(this.output, 0, 136, 110) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public void onTake(Player p, ItemStack stack) {
                BountyBoardMenu.this.onOutputTaken();
                super.onTake(p, stack);
            }
        });

        // Player inventory (3 rows x 9)
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 36 + col * 18, 137 + row * 18));
            }
        }
        // Hotbar
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(playerInventory, col, 36 + col * 18, 195));
        }
    }

    // ---- state ----

    public boolean isAccepted(int i) {
        return i >= 0 && i < 3 && this.data.get(ACCEPTED_BASE + i) != 0;
    }

    public boolean isCompleted(int i) {
        return i >= 0 && i < 3 && this.data.get(COMPLETED_BASE + i) != 0;
    }

    public boolean isSearching() {
        return this.data.get(SEARCHING) != 0;
    }

    /** Put the structure search here. Runs on the server thread. */
    private ItemStack createMap(int bounty) {
        return this.mapFor(bounty);
    }

    @Override
    public void broadcastChanges() {
        if (!this.player.level().isClientSide && this.isSearching()
                && this.player.level().getGameTime() >= this.searchAtTick) {
            this.foundMap = this.createMap(this.selected());
            this.data.set(SEARCHING, 0);
            this.updateOutput();
        }
        super.broadcastChanges();
    }

    private int selected() {
        return this.data.get(SELECTED) - 1;
    }

    private void setSelected(int i) {
        this.data.set(SELECTED, i + 1);
    }

    private void markAccepted(int i) {
        this.data.set(ACCEPTED_BASE + i, 1);
        if (!this.player.level().isClientSide) {
            int bits = this.player.getAttachedOrElse(ModAttachments.ACCEPTED_BOUNTIES, 0);
            this.player.setAttached(ModAttachments.ACCEPTED_BOUNTIES, bits | (1 << i));
        }
    }

    private void markCompleted(int i) {
        this.data.set(COMPLETED_BASE + i, 1);
        if (!this.player.level().isClientSide) {
            int bits = this.player.getAttachedOrElse(ModAttachments.COMPLETED_BOUNTIES, 0);
            this.player.setAttached(ModAttachments.COMPLETED_BOUNTIES, bits | (1 << i));
        }
    }

    /** True if the stack is a head belonging to an accepted, not-yet-completed bounty. */
    private static final int[] MINOR_REWARD = {6, 10, 16, 24}; // emeralds by tier

    /** True if this is the head for this player's active minor bounty. */
    private boolean isMinorHead(ItemStack stack) {
        if (this.minorState() != 2 || !stack.is(com.shioh.sengoku.init.BountyItemReg.WRAPPED_SEVERED_HEAD)) return false;
        var data = stack.get(com.shioh.sengoku.registry.ModDataComponents.SEVERED_HEAD);
        if (data == null || data.minor().isEmpty()) return false;
        var minor = data.minor().get();
        if (!minor.holder().equals(this.player.getUUID())) return false;
        if (this.player instanceof net.minecraft.server.level.ServerPlayer sp) {
            return com.shioh.sengoku.bounty.BountyLog.get(sp).active()
                    .map(a -> a.target().contract().equals(minor.contract())).orElse(false);
        }
        return minor.name() == this.minorName() && minor.title() == this.minorTitle(); // client guess
    }

    private boolean acceptsHead(ItemStack stack) {
        if (this.isMinorHead(stack)) return true;
        String owner = headOwner(stack);
        if (owner == null) return false;
        for (int i = 0; i < BOUNTIES.size(); i++) {
            if (this.isAccepted(i) && !this.isCompleted(i) && BOUNTIES.get(i).owner().equals(owner)) return true;
        }
        return false;
    }

    /** Accepted-but-not-completed bounty the head in the input belongs to, or -1. */
    private int rewardBounty() {
        String owner = headOwner(this.input.getItem(0));
        if (owner == null) return -1;
        for (int i = 0; i < BOUNTIES.size(); i++) {
            if (this.isAccepted(i) && !this.isCompleted(i) && BOUNTIES.get(i).owner().equals(owner)) return i;
        }
        return -1;
    }

    /** Server: an explorer map to the nearest undiscovered structure in the bounty's tag. Client: just the fallback item. */
    private ItemStack mapFor(int i) {
        Bounty b = BOUNTIES.get(i);
        if (!(this.player.level() instanceof ServerLevel serverLevel)) {
            return b.map().copy();
        }
        if (this.generatedMaps[i] == null) {
            this.generatedMaps[i] = this.generateMap(serverLevel, b);
        }
        return this.generatedMaps[i].copy();
    }

    /** A map to the nearest desert, for bounties with no structure. */
    private ItemStack desertMap(ServerLevel level, Bounty b) {
        var found = level.findClosestBiome3d(
                biome -> biome.is(net.minecraft.world.level.biome.Biomes.DESERT),
                this.player.blockPosition(), 6400, 32, 64);
        if (found == null) {
            this.player.displayClientMessage(Component.translatable("bounty.sengoku.no_structure"), true);
            return b.map().copy();
        }
        BlockPos pos = found.getFirst();
        ItemStack map = MapItem.create(level, pos.getX(), pos.getZ(), (byte) 2, true, true);
        MapItem.renderBiomePreviewMap(level, map);
        MapItemSavedData.addTargetDecoration(map, pos, "+", MapDecorationTypes.RED_X);
        map.set(DataComponents.ITEM_NAME, Component.translatable("bounty.sengoku.map.gashadokuro"));
        return map;
    }

    private ItemStack generateMap(ServerLevel level, Bounty b) {
        if (b.structure() == null) return this.desertMap(level, b);
        BlockPos found = level.findNearestMapStructure(b.structure(), this.player.blockPosition(), 50, false);
        if (found == null) {
            this.player.displayClientMessage(Component.translatable("bounty.sengoku.no_structure"), true);
            return b.map().copy();
        }
        ItemStack map = MapItem.create(level, found.getX(), found.getZ(), (byte) 2, true, true);
        MapItem.renderBiomePreviewMap(level, map);
        MapItemSavedData.addTargetDecoration(map, found, "+", MapDecorationTypes.RED_X);
        map.set(DataComponents.ITEM_NAME, Component.translatable("bounty.sengoku.map", b.owner()));
        return map;
    }

    private void updateOutput() {
        if (this.isMinorHead(this.input.getItem(0))) {
            int tier = net.minecraft.util.Mth.clamp(this.minorTier(), 0, 3);
            this.output.setItem(0, new ItemStack(Items.EMERALD, MINOR_REWARD[tier]));
            return;
        }
        if (this.selected() == MINOR_PAGE && this.rewardBounty() < 0) {
            this.output.setItem(0, this.minorBook());
            return;
        }
        int r = this.rewardBounty();
        if (r >= 0) {
            this.output.setItem(0, BOUNTIES.get(r).reward().copy());
            return;
        }
        int s = this.selected();
        if (s >= 0 && s < BOUNTIES.size() && !this.isAccepted(s) && !this.isCompleted(s)) {
            this.output.setItem(0, this.foundMap.copy()); // empty while still searching
        } else {
            this.output.setItem(0, ItemStack.EMPTY);
        }
    }

    /** Called when the player takes whatever is in the output slot. */
    private static final int[] MINOR_XP = {20, 35, 55, 80}; // by tier
    private static final int MAINLINE_XP = 150;

    /** XP and the writing sound for a turned-in bounty. Server only. */
    private void celebrateTurnIn(int xp) {
        if (!(this.player instanceof net.minecraft.server.level.ServerPlayer sp)) return;
        sp.giveExperiencePoints(xp);
        sp.level().playSound(null, sp.blockPosition(),
                net.minecraft.sounds.SoundEvents.UI_CARTOGRAPHY_TABLE_TAKE_RESULT,
                net.minecraft.sounds.SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    private void onOutputTaken() {
        ItemStack proof = this.input.getItem(0);
        if (this.isMinorHead(proof)) {
            proof.shrink(1);
            if (this.player instanceof net.minecraft.server.level.ServerPlayer sp) {
                this.celebrateTurnIn(MINOR_XP[net.minecraft.util.Mth.clamp(this.minorTier(), 0, 3)]);
                com.shioh.sengoku.bounty.BountyLog.complete(sp);
                this.syncMinor();
            }
            this.setSelected(-1);
            this.input.setItem(0, proof); // triggers updateOutput
            return;
        }
        if (this.selected() == MINOR_PAGE && this.rewardBounty() < 0) {
            if (this.player instanceof net.minecraft.server.level.ServerPlayer sp) {
                com.shioh.sengoku.bounty.BountyLog.accept(sp, this.boardKey); // does nothing for a spare copy
                this.syncMinor();
            }
            this.setSelected(-1);
            this.updateOutput();
            return;
        }
        int r = this.rewardBounty();
        if (r >= 0) {
            // reward taken: use up one proof item, mark the bounty completed
            ItemStack in = this.input.getItem(0);
            in.shrink(1);
            this.markCompleted(r);
            this.celebrateTurnIn(MAINLINE_XP);
            this.input.setItem(0, in); // triggers updateOutput
            return;
        }
        int s = this.selected();
        if (s >= 0 && s < BOUNTIES.size() && !this.isAccepted(s) && !this.isCompleted(s)) {
            // map taken: the bounty is now permanently accepted
            this.markAccepted(s);
            this.setSelected(-1);
            this.updateOutput();
        }
    }

    /** Poster click from the client (button id = bounty index). */
    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == MINOR_PAGE) {
            if (this.isSearching() || this.minorState() == 0) return false;
            this.setSelected(MINOR_PAGE);
            this.updateOutput();
            return true;
        }
        if (id == ABANDON_BUTTON) {
            if (player instanceof net.minecraft.server.level.ServerPlayer sp) {
                com.shioh.sengoku.bounty.BountyLog.abandon(sp);
                this.syncMinor();
                this.updateOutput();
            }
            return true;
        }
        if (id < 0 || id >= BOUNTIES.size()) return false;
        if (this.isAccepted(id) || this.isCompleted(id) || this.isSearching()) return false;
        if (id == this.selected() && !this.foundMap.isEmpty()) return true; // already made
        this.setSelected(id);
        this.foundMap = ItemStack.EMPTY;
        this.searchAtTick = player.level().getGameTime() + SEARCH_DELAY_TICKS;
        this.data.set(SEARCHING, 1);
        this.updateOutput();
        return true;
    }

    @Override
    public void slotsChanged(Container container) {
        if (container == this.input) {
            this.updateOutput();
        }
        super.slotsChanged(container);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        // give the input item back when the screen closes
        this.access.execute((level, pos) -> this.clearContainer(player, this.input));
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(this.access, player, TansuBlockReg.BOUNTY_BOARD);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack copy = stack.copy();

        if (index == OUTPUT_SLOT) {
            if (!this.moveItemStackTo(stack, PLAYER_START, PLAYER_END, true)) return ItemStack.EMPTY;
            if (!stack.isEmpty()) player.drop(stack.copy(), false); // inventory was nearly full
            slot.onTake(player, copy); // accepts the bounty / completes it and refreshes the output
            return copy;
        }

        if (index == INPUT_SLOT) {
            if (!this.moveItemStackTo(stack, PLAYER_START, PLAYER_END, false)) return ItemStack.EMPTY;
        } else {
            if (!this.moveItemStackTo(stack, INPUT_SLOT, INPUT_SLOT + 1, false)) {
                if (index < HOTBAR_START) {
                    if (!this.moveItemStackTo(stack, HOTBAR_START, PLAYER_END, false)) return ItemStack.EMPTY;
                } else if (!this.moveItemStackTo(stack, PLAYER_START, HOTBAR_START, false)) {
                    return ItemStack.EMPTY;
                }
            }
        }

        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        if (stack.getCount() == copy.getCount()) return ItemStack.EMPTY;
        slot.onTake(player, stack);
        return copy;
    }
}