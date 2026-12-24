package com.shioh.sengoku.screen;

import com.shioh.sengoku.Constants;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class BountyBoardScreen extends AbstractContainerScreen<BountyBoardMenu> {
    private static final ResourceLocation TEXTURE = Constants.ID("textures/gui/bounty_board.png");
    private static final ResourceLocation POSTERS = Constants.ID("textures/gui/bounties.png");
    private static final int TEX_W = 256;
    private static final int TEX_H = 312;

    // Sprites inside bounty_board.png
    private static final int PAGE_U = 0, PAGE_V = 250, PAGE_W = 42, PAGE_H = 62;
    private static final int PAGE_HOVER_U = 48;
    private static final int X_U = 95, X_V = 258, X_W = 38, X_H = 48;
    private static final int BOX_U = 11, BOX_V = 222, BOX_W = 18, BOX_H = 18;

    // Layout, relative to the GUI top-left
    private static final int WOOD_X = 10, WOOD_W = 210;
    private static final int PAGE_Y = 11;
    private static final int BOX_Y = PAGE_Y + PAGE_H + 2;
    private static final int VISIBLE = 3;
    private static final int ARROW_W = 12, ARROW_H = 16;
    private static final int ARROW_LEFT_X = 14, ARROW_RIGHT_X = 204, ARROW_Y = PAGE_Y + 23;

    private enum Status { ACTIVE, AVAILABLE, COMPLETED }

    /** id is the menu button id; done is the history index for finished minor bounties, else -1. */
    private record Entry(Status status, int id, int done) {}

    private int scroll;
    private Button abandonButton;

    public BountyBoardScreen(BountyBoardMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 230;
        this.imageHeight = 219;
    }

    @Override
    protected void init() {
        super.init();
        this.abandonButton = this.addRenderableWidget(Button.builder(
                        Component.translatable("bounty.sengoku.abandon"),
                        b -> this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, BountyBoardMenu.ABANDON_BUTTON))
                .bounds(this.leftPos + 162, this.topPos + 108, 58, 20)
                .build());
        this.abandonButton.visible = this.menu.minorState() == 2;
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        this.abandonButton.visible = this.menu.minorState() == 2;
    }

    // ---- list ----

    private List<Entry> entries() {
        List<Entry> list = new ArrayList<>();
        for (Status status : Status.values()) {
            // mainline first within each group
            for (int i = 0; i < BountyBoardMenu.BOUNTIES.size(); i++) {
                Status s = this.menu.isCompleted(i) ? Status.COMPLETED
                        : this.menu.isAccepted(i) ? Status.ACTIVE : Status.AVAILABLE;
                if (s == status) list.add(new Entry(s, i, -1));
            }
            if (status == Status.ACTIVE && this.menu.minorState() == 2
                    || status == Status.AVAILABLE && this.menu.minorState() == 1) {
                list.add(new Entry(status, BountyBoardMenu.MINOR_PAGE, -1));
            }
            if (status == Status.COMPLETED) {
                for (int i = 0; i < this.menu.doneCount(); i++) {
                    list.add(new Entry(status, BountyBoardMenu.MINOR_PAGE, i));
                }
            }
        }
        return list;
    }

    private int maxScroll() {
        return Math.max(0, this.entries().size() - VISIBLE);
    }

    private void scrollBy(int amount) {
        this.scroll = net.minecraft.util.Mth.clamp(this.scroll + amount, 0, this.maxScroll());
    }

    private static int pageX(int slot) {
        int gap = (WOOD_W - VISIBLE * PAGE_W) / 4;
        return WOOD_X + gap + slot * (PAGE_W + gap);
    }

    private static int boxX(int slot) {
        return pageX(slot) + (PAGE_W - BOX_W) / 2;
    }

    private boolean over(int x, int y, int w, int h, double mouseX, double mouseY) {
        return mouseX >= this.leftPos + x && mouseX < this.leftPos + x + w
                && mouseY >= this.topPos + y && mouseY < this.topPos + y + h;
    }

    private static boolean clickable(Entry e) {
        if (e.done() >= 0) return false;
        // the active minor bounty can be clicked again for a spare book
        return e.status() == Status.AVAILABLE
                || e.id() == BountyBoardMenu.MINOR_PAGE && e.status() == Status.ACTIVE;
    }

    private ItemStack rewardOf(Entry e) {
        if (e.done() >= 0) return new ItemStack(Items.EMERALD);
        if (e.id() == BountyBoardMenu.MINOR_PAGE) {
            return new ItemStack(Items.EMERALD, this.menu.minorState() == 2 ? this.menu.minorReward() : 1);
        }
        // Preview only; the real reward (emeralds) is set in BountyBoardMenu.BOUNTIES
        return switch (e.id()) {
            case 0 -> new ItemStack(com.shioh.sengoku.init.TamahaganeItemReg.TAMAHAGANE_UPGRADE_TEMPLATE);
            case 1 -> new ItemStack(com.shioh.sengoku.init.SeigunItemReg.FOREIGN_BRASS);
            case 2 -> new ItemStack(com.shioh.sengoku.init.SeigunItemReg.ROTTING_BONE);
            default -> BountyBoardMenu.BOUNTIES.get(e.id()).reward();
        };
    }

    // ---- drawing ----

    @Override
    protected void renderBg(GuiGraphics gui, float partialTick, int mouseX, int mouseY) {
        gui.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, TEX_W, TEX_H);
        this.scrollBy(0); // keep in range when the list changes

        List<Entry> list = this.entries();
        for (int slot = 0; slot < VISIBLE && this.scroll + slot < list.size(); slot++) {
            Entry e = list.get(this.scroll + slot);
            int px = this.leftPos + pageX(slot);
            int py = this.topPos + PAGE_Y;
            boolean dark = e.status() != Status.AVAILABLE
                    || this.over(pageX(slot), PAGE_Y, PAGE_W, PAGE_H, mouseX, mouseY);

            gui.blit(TEXTURE, px, py, dark ? PAGE_HOVER_U : PAGE_U, PAGE_V, PAGE_W, PAGE_H, TEX_W, TEX_H);
            int poster = e.id();
            if (e.id() == BountyBoardMenu.MINOR_PAGE) {
                poster += e.done() >= 0 ? this.menu.doneType(e.done()) : this.menu.minorType();
            }
            gui.blit(POSTERS, px, py, poster * PAGE_W, 0, PAGE_W, PAGE_H, TEX_W, TEX_H);

            gui.blit(TEXTURE, this.leftPos + boxX(slot), this.topPos + BOX_Y, BOX_U, BOX_V, BOX_W, BOX_H, TEX_W, TEX_H);
            ItemStack reward = this.rewardOf(e);
            int wx = this.leftPos + boxX(slot) + 1;
            int wy = this.topPos + BOX_Y + 1;
            gui.renderItem(reward, wx, wy);
            gui.renderItemDecorations(this.font, reward, wx, wy);

            if (e.status() == Status.COMPLETED) {
                gui.pose().pushPose();
                gui.pose().translate(0, 0, 250);
                gui.blit(TEXTURE, px + (PAGE_W - X_W) / 2, py + (PAGE_H - X_H) / 2, X_U, X_V, X_W, X_H, TEX_W, TEX_H);
                gui.pose().popPose();
            }
        }

        if (this.scroll > 0) this.drawArrow(gui, ARROW_LEFT_X, "<", mouseX, mouseY);
        if (this.scroll < this.maxScroll()) this.drawArrow(gui, ARROW_RIGHT_X, ">", mouseX, mouseY);
    }

    private void drawArrow(GuiGraphics gui, int x, String symbol, int mouseX, int mouseY) {
        boolean hovered = this.over(x, ARROW_Y, ARROW_W, ARROW_H, mouseX, mouseY);
        gui.drawString(this.font, symbol, this.leftPos + x + 3, this.topPos + ARROW_Y + 4,
                hovered ? 0xFFF2E3B3 : 0xFF8A7552);
    }

    /** Three dots between the input and output slots, lighting up in turn. */
    private void renderSearching(GuiGraphics gui) {
        int active = (int) (net.minecraft.Util.getMillis() / 250L % 3L);
        for (int i = 0; i < 3; i++) {
            int x = this.leftPos + 106 + i * 8;
            int y = this.topPos + 116;
            int grow = i == active ? 1 : 0;
            int color = i == active ? 0xFFF2E3B3 : 0xFF8A7552;
            gui.fill(x - grow, y - grow, x + 4 + grow, y + 4 + grow, color);
        }
    }

    // No title / "Inventory" labels (they would draw over the art)
    @Override
    protected void renderLabels(GuiGraphics gui, int mouseX, int mouseY) {
    }

    @Override
    public void render(GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
        super.render(gui, mouseX, mouseY, partialTick);
        if (this.menu.isSearching()) this.renderSearching(gui);
        this.renderTooltip(gui, mouseX, mouseY);
        this.renderBountyTooltips(gui, mouseX, mouseY);
    }

    private void renderBountyTooltips(GuiGraphics gui, int mouseX, int mouseY) {
        List<Entry> list = this.entries();
        for (int slot = 0; slot < VISIBLE && this.scroll + slot < list.size(); slot++) {
            Entry e = list.get(this.scroll + slot);
            if (this.over(boxX(slot) + 1, BOX_Y + 1, 16, 16, mouseX, mouseY)) {
                gui.renderTooltip(this.font, this.rewardOf(e), mouseX, mouseY);
                return;
            }
            if (!this.over(pageX(slot), PAGE_Y, PAGE_W, PAGE_H, mouseX, mouseY)) continue;

            List<Component> lines = new ArrayList<>();
            if (e.id() == BountyBoardMenu.MINOR_PAGE) {
                int name = e.done() >= 0 ? this.menu.doneName(e.done()) : this.menu.minorName();
                int title = e.done() >= 0 ? this.menu.doneTitle(e.done()) : this.menu.minorTitle();
                lines.add(Component.translatable("bounty.sengoku.full_name",
                        Component.translatable("bounty.sengoku.name_" + name),
                        Component.translatable("bounty.sengoku.title_" + title)));
                if (e.status() == Status.ACTIVE) {
                    lines.add(Component.translatable("bounty.sengoku.tier_" + this.menu.minorTier())
                            .withStyle(ChatFormatting.GRAY));
                }
            } else {
                lines.add(Component.translatable("bounty.sengoku.bounty_" + (e.id() + 1)));
            }
            if (e.status() == Status.COMPLETED) {
                lines.add(Component.translatable("bounty.sengoku.status.completed").withStyle(ChatFormatting.GRAY));
            } else if (e.status() == Status.ACTIVE) {
                lines.add(Component.translatable("bounty.sengoku.status.accepted").withStyle(ChatFormatting.GRAY));
            }
            gui.renderComponentTooltip(this.font, lines, mouseX, mouseY);
            return;
        }
    }

    // ---- input ----

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (this.scroll > 0 && this.over(ARROW_LEFT_X, ARROW_Y, ARROW_W, ARROW_H, mouseX, mouseY)) {
                this.clickSound();
                this.scrollBy(-1);
                return true;
            }
            if (this.scroll < this.maxScroll() && this.over(ARROW_RIGHT_X, ARROW_Y, ARROW_W, ARROW_H, mouseX, mouseY)) {
                this.clickSound();
                this.scrollBy(1);
                return true;
            }
            List<Entry> list = this.entries();
            for (int slot = 0; slot < VISIBLE && this.scroll + slot < list.size(); slot++) {
                if (!this.over(pageX(slot), PAGE_Y, PAGE_W, PAGE_H, mouseX, mouseY)) continue;
                Entry e = list.get(this.scroll + slot);
                if (clickable(e)) {
                    this.clickSound();
                    this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, e.id());
                }
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (this.over(WOOD_X, PAGE_Y, WOOD_W, BOX_Y + BOX_H - PAGE_Y, mouseX, mouseY) && scrollY != 0) {
            this.scrollBy(scrollY > 0 ? -1 : 1);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    private void clickSound() {
        this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
    }
}