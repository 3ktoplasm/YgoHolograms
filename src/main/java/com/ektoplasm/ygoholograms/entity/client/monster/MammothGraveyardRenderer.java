package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class MammothGraveyardRenderer extends MonsterHologramRenderer {
    public MammothGraveyardRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new MammothGraveyardModel());
    }

    @Override
    protected String getName() {
        return "mammoth_graveyard";
    }
}
