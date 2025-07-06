package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.card.NormalMonsterCardEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

public class NormalMonsterCardRenderer extends GeoEntityRenderer<NormalMonsterCardEntity> {
    public NormalMonsterCardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new NormalMonsterCardModel());
    }

    @Override
    public ResourceLocation getTextureLocation(NormalMonsterCardEntity instance) {
        return new ResourceLocation(YGOHolograms.MODID, "textures/entity/normal_monster_card_texture.png");
    }

    @Override
    public RenderType getRenderType(NormalMonsterCardEntity animatable, float partialTick, PoseStack poseStack,
                                    @Nullable MultiBufferSource bufferSource,
                                    @Nullable VertexConsumer buffer, int packedLight,
                                    ResourceLocation texture) {
        return super.getRenderType(animatable, partialTick, poseStack, bufferSource, buffer, packedLight, texture);
    }
}
