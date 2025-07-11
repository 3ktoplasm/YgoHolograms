package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class BlueEyesWhiteDragonRenderer extends MonsterHologramRenderer {
    public BlueEyesWhiteDragonRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new BlueEyesWhiteDragonModel());
    }

    @Override
    protected String getName() {
        return "blue_eyes_white_dragon";
    }
}
