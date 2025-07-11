package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

abstract public class MonsterHologramModel extends AnimatedGeoModel<MonsterHologramEntity> {

    abstract protected String getName();

    @Override
    public ResourceLocation getModelResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/" + getName() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/" + getName() + "_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "animations/" + getName() + ".animation.json");
    }
}
