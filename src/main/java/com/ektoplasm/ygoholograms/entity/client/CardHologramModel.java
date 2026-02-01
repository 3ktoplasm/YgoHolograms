package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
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
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/card/" + getGeoName());
    }

    @Override
    public ResourceLocation getTextureResource(CardHologramEntity entity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/card/" + entity.getTextureName() + "_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(CardHologramEntity animatable) {
        return null;
    }
}
