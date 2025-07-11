package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class PetitAngelRenderer extends MonsterHologramRenderer {
    public PetitAngelRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new PetitAngelModel());
    }

    @Override
    protected String getName() {
        return "petit_angel";
    }
}
