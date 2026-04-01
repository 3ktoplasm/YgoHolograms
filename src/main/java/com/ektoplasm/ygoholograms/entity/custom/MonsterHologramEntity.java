package com.ektoplasm.ygoholograms.entity.custom;

import com.ektoplasm.ygoholograms.Utils;
import com.ektoplasm.ygoholograms.YGOHolograms;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.Properties;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;

public class MonsterHologramEntity extends HologramEntity{
    public MonsterHologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected <E extends IAnimatable> PlayState predicate(AnimationEvent<E> event) {
        event.getController().setAnimation(new AnimationBuilder().addAnimation("idle"));
        return PlayState.CONTINUE;
    }

    public ResourceLocation getTextureResource() {
        CardHolder holder = getHolder();
        Properties card = holder.getCard();
        if (card != null && card.getName() != "") {
//            ResourceLocation resource = ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID,
//                    YGOHResourcePack.MONSTER_ASSETS_DIR + "textures/" + Utils.simplifyName(card.getName()) + ".png");
            if (Utils.monsterHasTexture(card.getName())) {
                return Utils.getMonsterTexture(card.getName());
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "textures/empty.png");
    }

    public ResourceLocation getGeoResource() {
        CardHolder holder = getHolder();
        Properties card = holder.getCard();
        if (card != null && card.getName() != "") {
//            ResourceLocation resource = ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID,
//                    YGOHResourcePack.MONSTER_ASSETS_DIR + "geo/" + Utils.simplifyName(card.getName()) + ".geo.json");
            if (Utils.monsterHasGeo(card.getName())) {
                return Utils.getMonsterGeo(card.getName());
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "geo/empty.geo.json");
    }

    public ResourceLocation getAnimationResource() {
        CardHolder holder = getHolder();
        Properties card = holder.getCard();
        if (card != null && card.getName() != "") {
//            ResourceLocation resource = ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID,
//                    YGOHResourcePack.MONSTER_ASSETS_DIR + "animations/" + Utils.simplifyName(card.getName()) + ".animation.json");
            if (Utils.monsterHasAnimation(card.getName())) {
                return Utils.getMonsterAnimation(card.getName());
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "animations/empty.animation.json");
    }
}
