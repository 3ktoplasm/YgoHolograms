package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.card.NormalMonsterCardEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class NormalMonsterCardModel extends AnimatedGeoModel<NormalMonsterCardEntity> {
    @Override
    public ResourceLocation getModelResource(NormalMonsterCardEntity entity) {
        return new ResourceLocation(YGOHolograms.MODID, "geo/normal_monster_card.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(NormalMonsterCardEntity entity) {
        return new ResourceLocation(YGOHolograms.MODID, "textures/entity/normal_monster_card_texture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(NormalMonsterCardEntity entity) {
        return null;
//        return new ResourceLocation(YGOHolograms.MODID, "animations/normal_monster_card.animation.json");
    }
}
