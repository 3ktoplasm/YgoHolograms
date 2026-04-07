package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class MonsterHologramModel extends AnimatedGeoModel<MonsterHologramEntity> {

     public MonsterHologramModel() {
         super();
     }

    @Override
    public ResourceLocation getModelResource(MonsterHologramEntity entity) {
        return entity.getGeoResource();
    }

    @Override
    public ResourceLocation getTextureResource(MonsterHologramEntity entity) {
        return entity.getTextureResource();
    }

    @Override
    public ResourceLocation getAnimationResource(MonsterHologramEntity entity) {
        return entity.getAnimationResource();
    }
}
