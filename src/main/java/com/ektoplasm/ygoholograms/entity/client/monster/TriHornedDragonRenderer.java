package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class TriHornedDragonRenderer extends MonsterHologramRenderer {
    public TriHornedDragonRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new TriHornedDragonModel());
    }

    @Override
    protected String getName() {
        return "tri_horned_dragon";
    }
}
