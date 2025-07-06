package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.monster.BigEyeEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.BlueEyesWhiteDragonEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class BlueEyesWhiteDragonModel extends AnimatedGeoModel<BlueEyesWhiteDragonEntity> {
    @Override
    public ResourceLocation getModelResource(BlueEyesWhiteDragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/blue_eyes_white_dragon.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BlueEyesWhiteDragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/blue_eyes_white_dragon_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(BlueEyesWhiteDragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "animations/blue_eyes_white_dragon.animation.json");
    }
}
