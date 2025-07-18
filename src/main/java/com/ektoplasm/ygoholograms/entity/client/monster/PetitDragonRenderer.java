package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class PetitDragonRenderer extends MonsterHologramRenderer {
    public PetitDragonRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new PetitDragonModel());
    }

    @Override
    protected String getName() {
        return "petit_dragon";
    }
}
