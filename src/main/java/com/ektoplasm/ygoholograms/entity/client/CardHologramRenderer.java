package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

public class CardHologramRenderer extends GeoEntityRenderer<CardHologramEntity> {
    private boolean vertical;

    public CardHologramRenderer(boolean vertical, EntityRendererProvider.Context renderManager) {
        super(renderManager, new CardHologramModel(vertical));
        this.vertical = vertical;
    }

    @Override
    public ResourceLocation getTextureLocation(CardHologramEntity entity) {
        return modelProvider.getTextureResource(entity);
//        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/card/" + entity.getTextureName() + "_texture.png");
    }

    @Override
    public RenderType getRenderType(CardHologramEntity animatable, float partialTick, PoseStack poseStack,
                                    @Nullable MultiBufferSource bufferSource,
                                    @Nullable VertexConsumer buffer, int packedLight,
                                    ResourceLocation texture) {
        return super.getRenderType(animatable, partialTick, poseStack, bufferSource, buffer, packedLight, texture);
    }
}
