package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class DarkMagicianRenderer extends MonsterHologramRenderer {
    public DarkMagicianRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new DarkMagicianModel());
    }

    @Override
    protected String getName() {
        return "dark_magician";
    }
}
