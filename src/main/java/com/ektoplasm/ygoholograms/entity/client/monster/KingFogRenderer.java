package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class KingFogRenderer extends MonsterHologramRenderer {
    public KingFogRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new KingFogModel());
    }

    @Override
    protected String getName() {
        return "king_fog";
    }
}
