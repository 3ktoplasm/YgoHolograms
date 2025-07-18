package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.network.PacketDistributor;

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

//    private ImageButton upAtkButton;
//    private ImageButton upDefButton;
//    private ImageButton downAtkButton;
//    private ImageButton downDefButton;

    public HologramProjectorScreen(HologramProjectorMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
    }

    @Override
    protected void init() {
        super.init();
        getMenu().getBlockEntity().getMonsterZones().forEach(monsterZone -> {
            monsterZone.upAtkButton = new ImageButton(this.leftPos + monsterZone.xUpAtkButton, this.topPos + monsterZone.yUpAtkButton, 9, 9, 0, 0, -1, UP_ATK_ICON, 9, 9, monsterZone::onButtonClicked);
            this.addRenderableWidget(monsterZone.upAtkButton);
            monsterZone.upDefButton = new ImageButton(this.leftPos + monsterZone.xUpDefButton, this.topPos + monsterZone.yUpDefButton, 9, 9, 0, 0, -1, UP_DEF_ICON, 9, 9, monsterZone::onButtonClicked);
            this.addRenderableWidget(monsterZone.upDefButton);
            monsterZone.downAtkButton = new ImageButton(this.leftPos + monsterZone.xDownAtkButton, this.topPos + monsterZone.yDownAtkButton, 9, 9, 0, 0, -1, DOWN_ATK_ICON, 9, 9, monsterZone::onButtonClicked);
            this.addRenderableWidget(monsterZone.downAtkButton);
            monsterZone.downDefButton = new ImageButton(this.leftPos + monsterZone.xDownDefButton, this.topPos + monsterZone.yDownDefButton, 9, 9, 0, 0, -1, DOWN_DEF_ICON, 9, 9, monsterZone::onButtonClicked);
            this.addRenderableWidget(monsterZone.downDefButton);
        });
//        upAtkButton = new ImageButton(this.leftPos + 79, this.topPos + 31, 9, 9, 0, 0, -1, UP_ATK_ICON, 9, 9, this::onButtonClicked);
//        this.addRenderableWidget(upAtkButton);
//        upDefButton = new ImageButton(this.leftPos + 88, this.topPos + 31, 9, 9, 0, 0, -1, UP_DEF_ICON, 9, 9, this::onButtonClicked);
//        this.addRenderableWidget(upDefButton);
//        downAtkButton = new ImageButton(this.leftPos + 79, this.topPos + 22, 9, 9, 0, 0, -1, DOWN_ATK_ICON, 9, 9, this::onButtonClicked);
//        this.addRenderableWidget(downAtkButton);
//        downDefButton = new ImageButton(this.leftPos + 88, this.topPos + 22, 9, 9, 0, 0, -1, DOWN_DEF_ICON, 9, 9, this::onButtonClicked);
//        this.addRenderableWidget(downDefButton);
    }

//    private void onButtonClicked(Button button) {
//        if (button == upAtkButton) {
//            this.getMenu().getBlockEntity().setBattlePosition(BattlePosition.UP_ATTACK);
//            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
//                    new HologramProjectorMessages.ChangeBattlePosition(this.getMenu().getBlockEntity().getBlockPos(), BattlePosition.UP_ATTACK));
//        } else if (button == upDefButton) {
//            this.getMenu().getBlockEntity().setBattlePosition(BattlePosition.UP_DEFENSE);
//            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
//                    new HologramProjectorMessages.ChangeBattlePosition(this.getMenu().getBlockEntity().getBlockPos(), BattlePosition.UP_DEFENSE));
//        } else if (button == downAtkButton) {
//            this.getMenu().getBlockEntity().setBattlePosition(BattlePosition.DOWN_ATTACK);
//            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
//                    new HologramProjectorMessages.ChangeBattlePosition(this.getMenu().getBlockEntity().getBlockPos(), BattlePosition.DOWN_ATTACK));
//        } else if (button == downDefButton) {
//            this.getMenu().getBlockEntity().setBattlePosition(BattlePosition.DOWN_DEFENSE);
//            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
//                    new HologramProjectorMessages.ChangeBattlePosition(this.getMenu().getBlockEntity().getBlockPos(), BattlePosition.DOWN_DEFENSE));
//        }
//    }

    @Override
    protected void renderBg(PoseStack pPoseStack, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        this.blit(pPoseStack, x, y, 0, 0, imageWidth, imageHeight);
        getMenu().getBlockEntity().getMonsterZones().forEach(monsterZone -> {
            switch (monsterZone.getBattlePosition()) {
                case UP_ATTACK -> this.blit(pPoseStack, x + monsterZone.xUpAtkButton, y + monsterZone.yUpAtkButton, 176, 0, 9, 9);
                case UP_DEFENSE -> this.blit(pPoseStack, x + monsterZone.xUpDefButton, y + monsterZone.yUpDefButton, 176, 0, 9, 9);
                case DOWN_ATTACK -> this.blit(pPoseStack, x + monsterZone.xDownAtkButton, y + monsterZone.yDownAtkButton, 176, 0, 9, 9);
                case DOWN_DEFENSE -> this.blit(pPoseStack, x + monsterZone.xDownDefButton, y + monsterZone.yDownDefButton, 176, 0, 9, 9);
            }
        });
//        upDefButton.renderButton(pPoseStack, pMouseX, pMouseY, pPartialTick);
//        this.addRenderableWidget(new ImageButton(x + 88, y + 21, 9, 9, 0, 0, 0,
//                UP_DEF_ICON, (Button pButton) -> {
//            this.getMenu().blockEntity.setBattlePosition(BattlePosition.DEFENSE);
//            System.out.println("YOU CLICKED!");
//            YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
//                    new HologramProjectorMessages.ChangeBattlePosition(this.getMenu().blockEntity.getBlockPos(), BattlePosition.DEFENSE));
//            ((ImageButton) pButton).setPosition(x + 88, y + 21);
//        }));

    }

    @Override
    public void render(PoseStack pPoseStack, int pMouseX, int pMouseY, float pPartialTick) {
        renderBackground(pPoseStack);
        super.render(pPoseStack, pMouseX, pMouseY, pPartialTick);
        renderTooltip(pPoseStack, pMouseX, pMouseY);
    }
}
