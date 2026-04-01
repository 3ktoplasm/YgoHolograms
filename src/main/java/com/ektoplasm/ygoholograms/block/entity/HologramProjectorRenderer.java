package com.ektoplasm.ygoholograms.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class HologramProjectorRenderer implements BlockEntityRenderer<HologramProjectorEntity> {

    public HologramProjectorRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(HologramProjectorEntity be,
                       float partialTick,
                       PoseStack poseStack,
                       MultiBufferSource buffer,
                       int packedLight,
                       int packedOverlay) {

        Component text = Component.literal(String.valueOf(be.lifePoints));
        if (text == null || text.getString().isEmpty()) return;

        poseStack.pushPose();

        // Position: center of block + slightly above
        poseStack.translate(0.5, 1.4, 0.5);

        // Make it face the camera (billboarding)
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        poseStack.mulPose(Vector3f.YP.rotationDegrees(-camera.getYRot()));
        poseStack.mulPose(Vector3f.XP.rotationDegrees(camera.getXRot()));

        // Scale down (font is huge in world space)
        float scale = 0.040f;
        poseStack.scale(-scale, -scale, scale);

        Font font = Minecraft.getInstance().font;

        float width = font.width(text);
        float x = -width / 2f;

        font.drawInBatch(
                text,
                x,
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
