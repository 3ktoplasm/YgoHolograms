package com.ektoplasm.ygoholograms.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import de.cas_ual_ty.ydm.duel.DuelState;
import de.cas_ual_ty.ydm.duel.playfield.ZoneOwner;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HoloDuelTileRenderer implements BlockEntityRenderer<HoloDuelTileEntity> {

    public HoloDuelTileRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(HoloDuelTileEntity be,
                       float partialTick,
                       PoseStack poseStack,
                       MultiBufferSource buffer,
                       int packedLight,
                       int packedOverlay) {

        Component lifePoints = Component.literal(String.valueOf(be.getMyLP()));

        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        float scale = 0.040f;
        Font font = Minecraft.getInstance().font;

        // Display my life points
        poseStack.pushPose();
        poseStack.translate(0.5, 1.4, 0.5);
        poseStack.mulPose(Vector3f.YP.rotationDegrees(-camera.getYRot()));
        poseStack.mulPose(Vector3f.XP.rotationDegrees(camera.getXRot()));
        poseStack.scale(-scale, -scale, scale);

        font.drawInBatch(
                lifePoints,
                - font.width(lifePoints) / 2f,
                0f,
                0xFFFFFFFF,
                false,
                poseStack.last().pose(),
                buffer,
                false,
                0,
                packedLight
        );

        poseStack.popPose();
    }
}
