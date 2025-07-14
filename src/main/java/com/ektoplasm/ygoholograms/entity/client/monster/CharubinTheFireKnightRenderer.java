package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class CharubinTheFireKnightRenderer extends MonsterHologramRenderer {
    public CharubinTheFireKnightRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new CharubinTheFireKnightModel());
    }

    @Override
    protected String getName() {
        return "charubin_the_fire_knight";
    }
}
