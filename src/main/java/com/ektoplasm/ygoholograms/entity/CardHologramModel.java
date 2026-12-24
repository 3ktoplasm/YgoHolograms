package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.YgoHolograms;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class CardHologramModel extends AnimatedGeoModel<CardHologramEntity> {
    private boolean vertical;

    public CardHologramModel(boolean vertical) {
        super();
        this.vertical = vertical;
    }

    public String getGeoName() {
        if (vertical) {
            return "vertical_card.geo.json";
        } else {
            return "card.geo.json";
        }
    }

    @Override
    public ResourceLocation getModelResource(CardHologramEntity object) {
        return ResourceLocation.fromNamespaceAndPath(YgoHolograms.MOD_ID, "geo/card/" + getGeoName());
    }

    @Override
    public ResourceLocation getTextureResource(CardHologramEntity entity) {
        return entity.getTextureResource();
    }

    @Override
    public ResourceLocation getAnimationResource(CardHologramEntity animatable) {
        return null;
    }
}
