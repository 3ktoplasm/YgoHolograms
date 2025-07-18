package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class DarkKingOfTheAbyssRenderer extends MonsterHologramRenderer {
    public DarkKingOfTheAbyssRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new DarkKingOfTheAbyssModel());
    }

    @Override
    protected String getName() {
        return "dark_king_of_the_abyss";
    }
}
