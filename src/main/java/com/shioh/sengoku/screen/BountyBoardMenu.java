package com.shioh.sengoku.screen;

import com.shioh.sengoku.init.TansuBlockReg;
import com.shioh.sengoku.registry.ModMenuTypes;
import com.shioh.sengoku.util.ModAttachments;
import java.util.List;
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
    private static final int DATA_COUNT = 7;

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
    public record Bounty(String owner, ItemStack map, ItemStack reward) {}

    // PLACEHOLDER bounties. Index = page, left to right (matches the poster order in bounties.png).
    public static final List<Bounty> BOUNTIES = List.of(
            new Bounty("Bounty Target 1", new ItemStack(Items.BONE), new ItemStack(Items.GOLD_INGOT, 2)),
            new Bounty("Bounty Target 2", new ItemStack(Items.BONE), new ItemStack(Items.IRON_INGOT, 3)),
            new Bounty("Bounty Target 3", new ItemStack(Items.BONE), new ItemStack(Items.EMERALD, 2))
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
    private boolean acceptsHead(ItemStack stack) {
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

    private void updateOutput() {
        int r = this.rewardBounty();
        if (r >= 0) {
            this.output.setItem(0, BOUNTIES.get(r).reward().copy());
            return;
        }
        int s = this.selected();
        if (s >= 0 && s < BOUNTIES.size() && !this.isAccepted(s) && !this.isCompleted(s)) {
            this.output.setItem(0, BOUNTIES.get(s).map().copy());
        } else {
            this.output.setItem(0, ItemStack.EMPTY);
        }
    }

    /** Called when the player takes whatever is in the output slot. */
    private void onOutputTaken() {
        int r = this.rewardBounty();
        if (r >= 0) {
            // reward taken: use up one proof item, mark the bounty completed
            ItemStack in = this.input.getItem(0);
            in.shrink(1);
            this.markCompleted(r);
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
        if (id < 0 || id >= BOUNTIES.size()) return false;
        if (this.isAccepted(id) || this.isCompleted(id)) return false;
        this.setSelected(id);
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