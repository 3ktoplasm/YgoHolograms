package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class MWarrior2Renderer extends MonsterHologramRenderer {
    public MWarrior2Renderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new MWarrior2Model());
    }

    @Override
    protected String getName() {
        return "m_warrior_2";
    }
}
