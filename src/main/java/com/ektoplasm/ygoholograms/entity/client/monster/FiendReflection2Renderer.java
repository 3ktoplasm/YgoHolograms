package com.ektoplasm.ygoholograms.entity.client.monster;


import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class FiendReflection2Renderer extends MonsterHologramRenderer {

    public FiendReflection2Renderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new FiendReflection2Model());
    }

    @Override
    protected String getName() {
        return "fiend_reflection_2";
    }
}
