package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class GiantSoldierOfStoneRenderer extends MonsterHologramRenderer {
    public GiantSoldierOfStoneRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new GiantSoldierOfStoneModel());
    }

    @Override
    protected String getName() {
        return "giant_soldier_of_stone";
    }
}
