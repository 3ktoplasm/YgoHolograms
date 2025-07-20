package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class ReaperOfTheCardsRenderer extends MonsterHologramRenderer {
    public ReaperOfTheCardsRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new ReaperOfTheCardsModel());
    }

    @Override
    protected String getName() {
        return "reaper_of_the_cards";
    }
}
