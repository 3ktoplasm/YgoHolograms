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
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "geo/monster/" + getName() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "textures/entity/monster/" + getName() + "_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MonsterHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "animations/monster/" + getName() + ".animation.json");
    }
}
