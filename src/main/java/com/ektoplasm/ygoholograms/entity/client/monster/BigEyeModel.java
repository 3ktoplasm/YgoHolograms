package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.monster.BigEyeEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class BigEyeModel extends AnimatedGeoModel<BigEyeEntity> {
    @Override
    public ResourceLocation getModelResource(BigEyeEntity bigEyeEntity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/big_eye.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BigEyeEntity bigEyeEntity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/big_eye_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(BigEyeEntity bigEyeEntity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "animations/big_eye.animation.json");
    }
}
