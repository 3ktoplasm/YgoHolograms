package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;

public class MonsterHologramRenderer extends GeoEntityRenderer<MonsterHologramEntity> {
//    private String name;

    public MonsterHologramRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new MonsterHologramModel());
//        this.name = name;
    }

//    public String getName() {
//        return name;
//    }

    @Override
    public ResourceLocation getTextureLocation(MonsterHologramEntity entity) {
        return modelProvider.getTextureResource(entity);
    }

    @Override
    public RenderType getRenderType(MonsterHologramEntity animatable, float partialTick, PoseStack poseStack,
                                    @Nullable MultiBufferSource bufferSource,
                                    @Nullable VertexConsumer buffer, int packedLight,
                                    ResourceLocation texture) {
        return RenderType.entityTranslucent(texture);
    }
}
