package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class The13thGraveRenderer extends MonsterHologramRenderer {
    public The13thGraveRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new The13thGraveModel());
    }

    @Override
    protected String getName() {
        return "the_13th_grave";
    }
}
