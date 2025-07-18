package com.ektoplasm.ygoholograms.entity.client.monster;

import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class MasakiTheLegendarySwordsmanRenderer extends MonsterHologramRenderer {
    public MasakiTheLegendarySwordsmanRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new MasakiTheLegendarySwordsmanModel());
    }

    @Override
    protected String getName() {
        return "masaki_the_legendary_swordsman";
    }
}
