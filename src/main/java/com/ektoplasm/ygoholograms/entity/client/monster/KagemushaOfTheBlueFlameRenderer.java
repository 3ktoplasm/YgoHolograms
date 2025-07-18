package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class KagemushaOfTheBlueFlameRenderer extends MonsterHologramRenderer {
    public KagemushaOfTheBlueFlameRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new KagemushaOfTheBlueFlameModel());
    }

    @Override
    protected String getName() {
        return "kagemusha_of_the_blue_flame";
    }
}
