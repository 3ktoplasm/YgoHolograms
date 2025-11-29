package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class HologramProjectorScreen extends AbstractContainerScreen<HologramProjectorMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/gui/hologram_projector_gui.png");
    public static final ResourceLocation UP_ATK_ICON =
            ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/gui/mon_up_atk_icon.png");
    public static final ResourceLocation UP_DEF_ICON =
            ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/gui/mon_up_def_icon.png");
    public static final ResourceLocation DOWN_ATK_ICON =
            ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/gui/down_atk_icon.png");
    public static final ResourceLocation DOWN_DEF_ICON =
            ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/gui/down_def_icon.png");
    public static final ResourceLocation ST_UP_ICON =
            ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/gui/st_up_icon.png");

    public HologramProjectorScreen(HologramProjectorMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
        imageHeight = 177;
        inventoryLabelY = imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();
        getMenu().getScreenZones().forEach(screenZone -> {
            if (screenZone instanceof MonsterScreenZone monsterScreenZone) {
                monsterScreenZone.upAtkButton = new ImageButton(this.leftPos + monsterScreenZone.xUpAtkButton, this.topPos + monsterScreenZone.yUpAtkButton, 9, 9, 0, 0, -1, UP_ATK_ICON, 9, 9, screenZone::onButtonClicked);
                this.addRenderableWidget(monsterScreenZone.upAtkButton);
                monsterScreenZone.upDefButton = new ImageButton(this.leftPos + monsterScreenZone.xUpDefButton, this.topPos + monsterScreenZone.yUpDefButton, 9, 9, 0, 0, -1, UP_DEF_ICON, 9, 9, screenZone::onButtonClicked);
                this.addRenderableWidget(monsterScreenZone.upDefButton);
                monsterScreenZone.downAtkButton = new ImageButton(this.leftPos + monsterScreenZone.xDownAtkButton, this.topPos + monsterScreenZone.yDownAtkButton, 9, 9, 0, 0, -1, DOWN_ATK_ICON, 9, 9, screenZone::onButtonClicked);
                this.addRenderableWidget(monsterScreenZone.downAtkButton);
                monsterScreenZone.downDefButton = new ImageButton(this.leftPos + monsterScreenZone.xDownDefButton, this.topPos + monsterScreenZone.yDownDefButton, 9, 9, 0, 0, -1, DOWN_DEF_ICON, 9, 9, screenZone::onButtonClicked);
                this.addRenderableWidget(monsterScreenZone.downDefButton);
            } else if (screenZone instanceof SpellTrapScreenZone screenSTZone) {
                screenSTZone.upButton = new ImageButton(this.leftPos + screenSTZone.xUpButton, this.topPos + screenSTZone.yUpButton, 9, 9, 0, 0, -1, ST_UP_ICON, 9, 9, screenZone::onButtonClicked);
                this.addRenderableWidget(screenSTZone.upButton);
                screenSTZone.downButton = new ImageButton(this.leftPos + screenSTZone.xDownButton, this.topPos + screenSTZone.yDownButton, 9, 9, 0, 0, -1, DOWN_ATK_ICON, 9, 9, screenZone::onButtonClicked);
                this.addRenderableWidget(screenSTZone.downButton);
            }
        });
    }

    @Override
    protected void renderBg(PoseStack pPoseStack, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        this.blit(pPoseStack, x, y, 0, 0, imageWidth, imageHeight);
        getMenu().getScreenZones().forEach(screenZone -> {
            if (screenZone instanceof MonsterScreenZone monsterScreenZone) {
                switch (monsterScreenZone.getZone().getBattlePosition()) {
                    case UP_ATTACK ->
                            this.blit(pPoseStack, x + monsterScreenZone.xUpAtkButton, y + monsterScreenZone.yUpAtkButton, 176, 0, 9, 9);
                    case UP_DEFENSE ->
                            this.blit(pPoseStack, x + monsterScreenZone.xUpDefButton, y + monsterScreenZone.yUpDefButton, 176, 0, 9, 9);
                    case DOWN_ATTACK ->
                            this.blit(pPoseStack, x + monsterScreenZone.xDownAtkButton, y + monsterScreenZone.yDownAtkButton, 176, 0, 9, 9);
                    case DOWN_DEFENSE ->
                            this.blit(pPoseStack, x + monsterScreenZone.xDownDefButton, y + monsterScreenZone.yDownDefButton, 176, 0, 9, 9);
                }
            } else if (screenZone instanceof SpellTrapScreenZone screenSTZone) {
                if (screenSTZone.getZone().getBattlePosition().isFaceUp()) {
                    this.blit(pPoseStack, x + screenSTZone.xUpButton, y + screenSTZone.yUpButton, 176, 0, 9, 9);
                } else {
                    this.blit(pPoseStack, x + screenSTZone.xDownButton, y + screenSTZone.yDownButton, 176, 0, 9, 9);
                }
            }
        });
    }

    @Override
    public void render(PoseStack pPoseStack, int pMouseX, int pMouseY, float pPartialTick) {
        renderBackground(pPoseStack);
        super.render(pPoseStack, pMouseX, pMouseY, pPartialTick);
        renderTooltip(pPoseStack, pMouseX, pMouseY);
    }
}
