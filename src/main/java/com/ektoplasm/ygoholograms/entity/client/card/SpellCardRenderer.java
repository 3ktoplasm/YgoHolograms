package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class SpellCardRenderer extends CardHologramRenderer {
    public SpellCardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new SpellCardModel());
    }

    @Override
    protected String getName() {
        return "spell_card";
    }
}
