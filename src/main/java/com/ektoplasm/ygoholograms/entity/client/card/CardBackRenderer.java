package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class CardBackRenderer extends CardHologramRenderer {
    public CardBackRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new CardBackModel());
    }

    @Override
    protected String getName() {
        return "card_back";
    }
}
