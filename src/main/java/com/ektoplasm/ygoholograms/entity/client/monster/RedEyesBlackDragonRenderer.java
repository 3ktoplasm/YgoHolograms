package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class RedEyesBlackDragonRenderer extends MonsterHologramRenderer {
    public RedEyesBlackDragonRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new RedEyesBlackDragonModel());
    }

    @Override
    protected String getName() {
        return "red_eyes_black_dragon";
    }
}
