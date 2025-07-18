package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class GreenPhantomKingRenderer extends MonsterHologramRenderer {
    public GreenPhantomKingRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new GreenPhantomKingModel());
    }

    @Override
    protected String getName() {
        return "green_phantom_king";
    }
}
