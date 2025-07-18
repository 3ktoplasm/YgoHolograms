package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class MysticalElfRenderer extends MonsterHologramRenderer {
    public MysticalElfRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new MysticalElfModel());
    }

    @Override
    protected String getName() {
        return "mystical_elf";
    }
}
