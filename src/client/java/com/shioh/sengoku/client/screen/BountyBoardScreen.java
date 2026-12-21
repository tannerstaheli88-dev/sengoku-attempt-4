package com.shioh.sengoku.screen;

import com.shioh.sengoku.Constants;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;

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
    // Posters inside bounties.png: poster i is at u = i * PAGE_W, v = 0 (same size as a page)

    // Layout, relative to the GUI top-left
    private static final int WOOD_X = 10, WOOD_W = 210;
    private static final int PAGE_Y = 11;
    private static final int BOX_Y = PAGE_Y + PAGE_H + 2;

    public BountyBoardScreen(BountyBoardMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 230;
        this.imageHeight = 219;
    }

    private static int pageX(int i) {
        int gap = (WOOD_W - 3 * PAGE_W) / 4;
        return WOOD_X + gap + i * (PAGE_W + gap);
    }

    private static int boxX(int i) {
        return pageX(i) + (PAGE_W - BOX_W) / 2;
    }

    private boolean overPage(int i, double mouseX, double mouseY) {
        int px = this.leftPos + pageX(i);
        int py = this.topPos + PAGE_Y;
        return mouseX >= px && mouseX < px + PAGE_W && mouseY >= py && mouseY < py + PAGE_H;
    }

    private boolean overReward(int i, int mouseX, int mouseY) {
        int x = this.leftPos + boxX(i) + 1;
        int y = this.topPos + BOX_Y + 1;
        return mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16;
    }

    @Override
    protected void renderBg(GuiGraphics gui, float partialTick, int mouseX, int mouseY) {
        gui.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, TEX_W, TEX_H);

        for (int i = 0; i < BountyBoardMenu.BOUNTIES.size() && i < 3; i++) {
            boolean completed = this.menu.isCompleted(i);
            boolean taken = completed || this.menu.isAccepted(i);
            boolean hovered = !taken && this.overPage(i, mouseX, mouseY);
            int px = this.leftPos + pageX(i);
            int py = this.topPos + PAGE_Y;

            // page (hover variant when hovered or already taken), then the poster on top
            gui.blit(TEXTURE, px, py, (taken || hovered) ? PAGE_HOVER_U : PAGE_U, PAGE_V, PAGE_W, PAGE_H, TEX_W, TEX_H);
            gui.blit(POSTERS, px, py, i * PAGE_W, 0, PAGE_W, PAGE_H, TEX_W, TEX_H);

            // reward preview box under the page
            gui.blit(TEXTURE, this.leftPos + boxX(i), this.topPos + BOX_Y, BOX_U, BOX_V, BOX_W, BOX_H, TEX_W, TEX_H);
            BountyBoardMenu.Bounty bounty = BountyBoardMenu.BOUNTIES.get(i);
            int wx = this.leftPos + boxX(i) + 1;
            int wy = this.topPos + BOX_Y + 1;
            gui.renderItem(bounty.reward(), wx, wy);
            gui.renderItemDecorations(this.font, bounty.reward(), wx, wy);

            // X over a completed bounty
            if (completed) {
                gui.pose().pushPose();
                gui.pose().translate(0, 0, 250);
                gui.blit(TEXTURE, px + (PAGE_W - X_W) / 2, py + (PAGE_H - X_H) / 2, X_U, X_V, X_W, X_H, TEX_W, TEX_H);
                gui.pose().popPose();
            }
        }
    }

    // No title / "Inventory" labels (they would draw over the art)
    @Override
    protected void renderLabels(GuiGraphics gui, int mouseX, int mouseY) {
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (int i = 0; i < BountyBoardMenu.BOUNTIES.size() && i < 3; i++) {
                if (this.overPage(i, mouseX, mouseY)) {
                    if (!this.menu.isAccepted(i) && !this.menu.isCompleted(i)) {
                        this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, i);
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void render(GuiGraphics gui, int mouseX, int mouseY, float partialTick) {
        super.render(gui, mouseX, mouseY, partialTick);
        this.renderTooltip(gui, mouseX, mouseY);
        this.renderBountyTooltips(gui, mouseX, mouseY);
    }

    private void renderBountyTooltips(GuiGraphics gui, int mouseX, int mouseY) {
        for (int i = 0; i < BountyBoardMenu.BOUNTIES.size() && i < 3; i++) {
            if (this.overReward(i, mouseX, mouseY)) {
                gui.renderTooltip(this.font, BountyBoardMenu.BOUNTIES.get(i).reward(), mouseX, mouseY);
                return;
            }
            if (this.overPage(i, mouseX, mouseY)) {
                List<Component> lines = new ArrayList<>();
                lines.add(Component.translatable("bounty.sengoku.bounty_" + (i + 1)));
                if (this.menu.isCompleted(i)) {
                    lines.add(Component.translatable("bounty.sengoku.status.completed").withStyle(ChatFormatting.GRAY));
                } else if (this.menu.isAccepted(i)) {
                    lines.add(Component.translatable("bounty.sengoku.status.accepted").withStyle(ChatFormatting.GRAY));
                }
                gui.renderComponentTooltip(this.font, lines, mouseX, mouseY);
                return;
            }
        }
    }
}