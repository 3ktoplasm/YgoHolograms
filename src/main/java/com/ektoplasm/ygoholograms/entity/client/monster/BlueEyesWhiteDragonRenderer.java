package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.monster.BlueEyesWhiteDragonEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

public class BlueEyesWhiteDragonRenderer extends GeoEntityRenderer<BlueEyesWhiteDragonEntity> {
    public BlueEyesWhiteDragonRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new BlueEyesWhiteDragonModel());
    }

    @Override
    public ResourceLocation getTextureLocation(BlueEyesWhiteDragonEntity instance) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/blue_eyes_white_dragon_texture.png");
    }

    @Override
    public RenderType getRenderType(BlueEyesWhiteDragonEntity animatable, float partialTick, PoseStack poseStack,
                                    @Nullable MultiBufferSource bufferSource,
                                    @Nullable VertexConsumer buffer, int packedLight,
                                    ResourceLocation texture) {
        return super.getRenderType(animatable, partialTick, poseStack, bufferSource, buffer, packedLight, texture);
    }
}
