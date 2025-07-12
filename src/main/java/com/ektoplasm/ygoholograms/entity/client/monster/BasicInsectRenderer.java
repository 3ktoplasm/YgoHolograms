package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class BasicInsectRenderer extends MonsterHologramRenderer {
    public BasicInsectRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new BasicInsectModel());
    }

    @Override
    protected String getName() {
        return "basic_insect";
    }
}
