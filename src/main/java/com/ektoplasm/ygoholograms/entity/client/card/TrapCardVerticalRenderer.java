package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class TrapCardVerticalRenderer extends CardHologramRenderer {
    public TrapCardVerticalRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new TrapCardVerticalModel());
    }

    @Override
    protected String getName() {
        return "trap_card_vertical";
    }
}
