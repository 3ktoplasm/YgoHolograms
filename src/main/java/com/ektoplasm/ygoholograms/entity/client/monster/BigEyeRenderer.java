package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class BigEyeRenderer extends MonsterHologramRenderer {

    public BigEyeRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new BigEyeModel());
    }

    @Override
    protected String getName() {
        return "big_eye";
    }
}
