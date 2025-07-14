package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class TrialOfNightmareRenderer extends MonsterHologramRenderer {
    public TrialOfNightmareRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new TrialOfNightmareModel());
    }

    @Override
    protected String getName() {
        return "trial_of_nightmare";
    }
}
