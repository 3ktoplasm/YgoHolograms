package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class CardHologramModel extends AnimatedGeoModel<CardHologramEntity> {
    private String name;

    public CardHologramModel(String name) {
        super();
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public ResourceLocation getModelResource(CardHologramEntity object) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/card/" + getName() + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(CardHologramEntity object) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/card/" + getName() + "_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(CardHologramEntity animatable) {
        return null;
    }
}
