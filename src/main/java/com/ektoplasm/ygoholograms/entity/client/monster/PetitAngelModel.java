package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.monster.PetitAngelEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class PetitAngelModel extends AnimatedGeoModel<PetitAngelEntity> {
    @Override
    public ResourceLocation getModelResource(PetitAngelEntity petitAngelEntity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "geo/petit_angel.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(PetitAngelEntity petitAngelEntity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "textures/entity/petit_angel_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(PetitAngelEntity petitAngelEntity) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MODID, "animations/petit_angel.animation.json");
    }
}
