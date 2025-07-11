package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class NormalMonsterCardRenderer extends CardHologramRenderer {
    public NormalMonsterCardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new NormalMonsterCardModel());
    }

    @Override
    protected String getName() {
        return "normal_monster_card";
    }
}
