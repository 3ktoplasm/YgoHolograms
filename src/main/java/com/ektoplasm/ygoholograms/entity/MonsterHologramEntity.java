package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.Config;
import com.ektoplasm.ygoholograms.resources.ResourceProvider;
import com.ektoplasm.ygoholograms.YGOHolograms;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.Properties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;

public class MonsterHologramEntity extends HologramEntity{
    public MonsterHologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    // Prevents monster holograms from stopping to render when looked at from indirect angles.
    @Override
    public @NotNull AABB getBoundingBoxForCulling() {
        return super.getBoundingBoxForCulling().inflate(3.0D);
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
            if (ResourceProvider.monsterHasTexture(card.getName()) && Config.useMonsterModels) {
                return ResourceProvider.getMonsterTexture(card.getName());
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "textures/empty.png");
    }

    public ResourceLocation getGeoResource() {
        CardHolder holder = getHolder();
        Properties card = holder.getCard();
        if (card != null && card.getName() != "") {
            if (ResourceProvider.monsterHasGeo(card.getName()) && Config.useMonsterModels) {
                return ResourceProvider.getMonsterGeo(card.getName());
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "geo/empty.geo.json");
    }

    public ResourceLocation getAnimationResource() {
        CardHolder holder = getHolder();
        Properties card = holder.getCard();
        if (card != null && card.getName() != "") {
            if (ResourceProvider.monsterHasAnimation(card.getName()) && Config.useMonsterModels) {
                return ResourceProvider.getMonsterAnimation(card.getName());
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "animations/empty.animation.json");
    }
}
