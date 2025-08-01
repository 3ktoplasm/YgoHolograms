package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.block.entity.MonsterZone;
import com.ektoplasm.ygoholograms.block.entity.SpellTrapZone;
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
        getMenu().getBlockEntity().getZones().forEach(zone -> {
            if (zone instanceof MonsterZone monsterZone) {
                monsterZone.upAtkButton = new ImageButton(this.leftPos + monsterZone.xUpAtkButton, this.topPos + monsterZone.yUpAtkButton, 9, 9, 0, 0, -1, UP_ATK_ICON, 9, 9, monsterZone::onButtonClicked);
                this.addRenderableWidget(monsterZone.upAtkButton);
                monsterZone.upDefButton = new ImageButton(this.leftPos + monsterZone.xUpDefButton, this.topPos + monsterZone.yUpDefButton, 9, 9, 0, 0, -1, UP_DEF_ICON, 9, 9, monsterZone::onButtonClicked);
                this.addRenderableWidget(monsterZone.upDefButton);
                monsterZone.downAtkButton = new ImageButton(this.leftPos + monsterZone.xDownAtkButton, this.topPos + monsterZone.yDownAtkButton, 9, 9, 0, 0, -1, DOWN_ATK_ICON, 9, 9, monsterZone::onButtonClicked);
                this.addRenderableWidget(monsterZone.downAtkButton);
                monsterZone.downDefButton = new ImageButton(this.leftPos + monsterZone.xDownDefButton, this.topPos + monsterZone.yDownDefButton, 9, 9, 0, 0, -1, DOWN_DEF_ICON, 9, 9, monsterZone::onButtonClicked);
                this.addRenderableWidget(monsterZone.downDefButton);
            } else if (zone instanceof SpellTrapZone stZone) {
                stZone.upButton = new ImageButton(this.leftPos + stZone.xUpButton, this.topPos + stZone.yUpButton, 9, 9, 0, 0, -1, ST_UP_ICON, 9, 9, stZone::onButtonClicked);
                this.addRenderableWidget(stZone.upButton);
                stZone.downButton = new ImageButton(this.leftPos + stZone.xDownButton, this.topPos + stZone.yDownButton, 9, 9, 0, 0, -1, DOWN_ATK_ICON, 9, 9, stZone::onButtonClicked);
                this.addRenderableWidget(stZone.downButton);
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
        getMenu().getBlockEntity().getZones().forEach(zone -> {
            if (zone instanceof MonsterZone monsterZone) {
                switch (monsterZone.getBattlePosition()) {
                    case UP_ATTACK ->
                            this.blit(pPoseStack, x + monsterZone.xUpAtkButton, y + monsterZone.yUpAtkButton, 176, 0, 9, 9);
                    case UP_DEFENSE ->
                            this.blit(pPoseStack, x + monsterZone.xUpDefButton, y + monsterZone.yUpDefButton, 176, 0, 9, 9);
                    case DOWN_ATTACK ->
                            this.blit(pPoseStack, x + monsterZone.xDownAtkButton, y + monsterZone.yDownAtkButton, 176, 0, 9, 9);
                    case DOWN_DEFENSE ->
                            this.blit(pPoseStack, x + monsterZone.xDownDefButton, y + monsterZone.yDownDefButton, 176, 0, 9, 9);
                }
            } else if (zone instanceof SpellTrapZone stZone) {
                if (stZone.getBattlePosition().isFaceUp()) {
                    this.blit(pPoseStack, x + stZone.xUpButton, y + stZone.yUpButton, 176, 0, 9, 9);
                } else {
                    this.blit(pPoseStack, x + stZone.xDownButton, y + stZone.yDownButton, 176, 0, 9, 9);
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
