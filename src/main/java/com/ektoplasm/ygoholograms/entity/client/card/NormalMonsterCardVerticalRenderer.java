package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class NormalMonsterCardVerticalRenderer extends CardHologramRenderer {
    public NormalMonsterCardVerticalRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new NormalMonsterCardVerticalModel());
    }

    @Override
    protected String getName() {
        return "normal_monster_card_vertical";
    }
}
