package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class GaiaTheFierceKnightRenderer extends MonsterHologramRenderer {
    public GaiaTheFierceKnightRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new GaiaTheFierceKnightModel());
    }

    @Override
    protected String getName() {
        return "gaia_the_fierce_knight";
    }
}
