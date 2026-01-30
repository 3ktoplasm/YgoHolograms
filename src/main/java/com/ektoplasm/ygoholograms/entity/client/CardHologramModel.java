package com.ektoplasm.ygoholograms.entity.client;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class CardHologramModel extends AnimatedGeoModel<CardHologramEntity> {
    private String name;
    private boolean vertical;

    public CardHologramModel(String name, boolean vertical) {
        super();
        this.name = name;
        this.vertical = vertical;
    }

    public String getGeoName() {
        if (vertical) {
            return "vertical_card.geo.json";
        } else {
            return "card.geo.json";
        }
    }
    public String getTextureName() {
        return name + "_texture.png";
    }

    @Override
    public ResourceLocation getModelResource(CardHologramEntity object) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/card/" + getGeoName());
    }

    @Override
    public ResourceLocation getTextureResource(CardHologramEntity object) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/card/" + getTextureName());
    }

    @Override
    public ResourceLocation getAnimationResource(CardHologramEntity animatable) {
        return null;
    }
}
