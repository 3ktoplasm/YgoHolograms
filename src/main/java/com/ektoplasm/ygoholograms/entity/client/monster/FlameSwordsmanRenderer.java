package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class FlameSwordsmanRenderer extends MonsterHologramRenderer {
    public FlameSwordsmanRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new FlameSwordsmanModel());
    }

    @Override
    protected String getName() {
        return "flame_swordsman";
    }
}
