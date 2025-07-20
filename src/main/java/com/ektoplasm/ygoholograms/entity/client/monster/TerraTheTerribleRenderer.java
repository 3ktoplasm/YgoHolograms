package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class TerraTheTerribleRenderer extends MonsterHologramRenderer {
    public TerraTheTerribleRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new TerraTheTerribleModel());
    }

    @Override
    protected String getName() {
        return "terra_the_terrible";
    }
}
