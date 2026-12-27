package com.teammetallurgy.aquaculture.client.gui.screen;

import com.teammetallurgy.aquaculture.Aquaculture;
import com.teammetallurgy.aquaculture.inventory.container.TackleBoxContainer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import javax.annotation.Nonnull;

public class TackleBoxScreen extends AbstractContainerScreen<TackleBoxContainer> {
    private static final Identifier TACKLE_BOX_GUI = Identifier.fromNamespaceAndPath(Aquaculture.MOD_ID, "textures/gui/container/tackle_box.png");

    public TackleBoxScreen(TackleBoxContainer tackleBoxContainer, Inventory playerInventory, Component title) {
        super(tackleBoxContainer, playerInventory, title, 176, 172);
    }

    @Override
    protected void extractLabels(@Nonnull GuiGraphicsExtractor guiGraphics) {
        guiGraphics.text(this.font, this.title, 100, 6, -12566464, false);
        guiGraphics.text(this.font, this.playerInventoryTitle, 8, (this.imageHeight - 96 + 4), -12566464, false);
    }

    @Override
    public void extractBackground(@Nonnull GuiGraphicsExtractor guiGraphics) {
        super.extractBackground(guiGraphics);
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;
        renderSlot(x, y, 0, 0, this.imageWidth, this.imageHeight, guiGraphics);

        if (this.menu.slotHook != null && this.menu.slotHook.isActive()) { //Only checking one slot, since they're all disabled at the same time
            if (this.menu.slotHook.hasItem()) {
                this.renderEmptySlot(x + 105, y + 43, guiGraphics);
            } else {
                renderSlot(x + 105, y + 43, 176, 0, 18, 18, guiGraphics);
            }
            if (this.menu.slotBait.hasItem()) {
                this.renderEmptySlot(x + 128, y + 43, guiGraphics);
            } else {
                renderSlot(x + 128, y + 43, 176, 18, 18, 18, guiGraphics);
            }
            if (this.menu.slotLine.hasItem()) {
                this.renderEmptySlot(x + 105, y + 66, guiGraphics);
            } else {
                renderSlot(x + 105, y + 66, 176, 36, 18, 18, guiGraphics);
            }
            if (this.menu.slotBobber.hasItem()) {
                this.renderEmptySlot(x + 128, y + 66, guiGraphics);
            } else {
                renderSlot(x + 128, y + 66, 176, 54, 18, 18, guiGraphics);
            }
        }
    }

    private void renderSlot(int x, int y, int uOffset, int vOffset, int uWidth, int vHeight, GuiGraphicsExtractor guiGraphics) {
        guiGraphics.blit(GuiPipeline.TEXTURED, TACKLE_BOX_GUI, x, y, uOffset, vOffset, uWidth, vHeight, 256, 256);
    }

    private void renderEmptySlot(int x, int y, GuiGraphicsExtractor guiGraphics) {
        guiGraphics.blit(GuiPipeline.TEXTURED, TackleBoxScreen.TACKLE_BOX_GUI, x, y, 7, 7, 18, 18, 256, 256);
    }
}