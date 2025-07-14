package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class EffectMonsterCardRenderer extends CardHologramRenderer {
    public EffectMonsterCardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EffectMonsterCardModel());
    }

    @Override
    protected String getName() {
        return "effect_monster_card";
    }
}
