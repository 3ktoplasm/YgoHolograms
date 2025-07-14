package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class FusionMonsterCardRenderer extends CardHologramRenderer {
    public FusionMonsterCardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new FusionMonsterCardModel());
    }

    @Override
    protected String getName() {
        return "fusion_monster_card";
    }
}
