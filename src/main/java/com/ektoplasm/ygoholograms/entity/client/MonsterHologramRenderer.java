package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.HologramEntity;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

abstract public class MonsterHologramRenderer extends GeoEntityRenderer<MonsterHologramEntity> {
    public MonsterHologramRenderer(EntityRendererProvider.Context renderManager, AnimatedGeoModel<MonsterHologramEntity> modelProvider) {
        super(renderManager, modelProvider);
    }

    abstract protected String getName();

    @Override
    public ResourceLocation getTextureLocation(MonsterHologramEntity instance) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/" + getName() + "_texture.png");
    }

    @Override
    public RenderType getRenderType(MonsterHologramEntity animatable, float partialTick, PoseStack poseStack,
                                    @Nullable MultiBufferSource bufferSource,
                                    @Nullable VertexConsumer buffer, int packedLight,
                                    ResourceLocation texture) {
        return super.getRenderType(animatable, partialTick, poseStack, bufferSource, buffer, packedLight, texture);
    }
}
