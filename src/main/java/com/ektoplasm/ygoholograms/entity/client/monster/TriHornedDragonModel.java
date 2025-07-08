package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.monster.BlueEyesWhiteDragonEntity;
import com.ektoplasm.ygoholograms.entity.custom.monster.TriHornedDragonEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class TriHornedDragonModel extends AnimatedGeoModel<TriHornedDragonEntity> {
    @Override
    public ResourceLocation getModelResource(TriHornedDragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/tri_horned_dragon.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(TriHornedDragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/tri_horned_dragon_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(TriHornedDragonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "animations/tri_horned_dragon.animation.json");
    }
}
