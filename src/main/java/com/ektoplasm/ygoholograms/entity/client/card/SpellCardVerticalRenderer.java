package com.ektoplasm.ygoholograms.entity.client.card;

import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class SpellCardVerticalRenderer extends CardHologramRenderer {
    public SpellCardVerticalRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new SpellCardVerticalModel());
    }

    @Override
    protected String getName() {
        return "spell_card_vertical";
    }
}
