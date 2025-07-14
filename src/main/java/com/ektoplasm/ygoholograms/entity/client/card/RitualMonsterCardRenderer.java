package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class RitualMonsterCardRenderer extends CardHologramRenderer {
    public RitualMonsterCardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new RitualMonsterCardModel());
    }

    @Override
    protected String getName() {
        return "ritual_monster_card";
    }
}
