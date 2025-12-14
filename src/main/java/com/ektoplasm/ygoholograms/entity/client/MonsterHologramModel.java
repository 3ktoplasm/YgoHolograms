package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class MonsterHologramModel extends AnimatedGeoModel<MonsterHologramEntity> {
     private String name;

     public MonsterHologramModel(String name) {
         super();
         this.name = name;
     }

    public String getName() {
         return name;
    }

    @Override
    public ResourceLocation getModelResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/monster/" + getName() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/monster/" + getName() + "_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "animations/monster/" + getName() + ".animation.json");
    }
}
