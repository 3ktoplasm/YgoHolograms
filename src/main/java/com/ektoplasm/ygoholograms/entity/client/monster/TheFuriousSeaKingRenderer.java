package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class TheFuriousSeaKingRenderer extends MonsterHologramRenderer {
    public TheFuriousSeaKingRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new TheFuriousSeaKingModel());
    }

    @Override
    protected String getName() {
        return "the_furious_sea_king";
    }
}
