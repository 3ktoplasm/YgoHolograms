package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class HitotsuMeGiantRenderer extends MonsterHologramRenderer {
    public HitotsuMeGiantRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new HitotsuMeGiantModel());
    }

    @Override
    protected String getName() {
        return "hitotsu_me_giant";
    }
}
