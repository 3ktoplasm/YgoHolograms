package com.ektoplasm.ygoholograms.entity.custom;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.core.manager.AnimationFactory;
import software.bernie.geckolib3.util.GeckoLibUtil;

abstract public class HologramEntity extends Mob implements IAnimatable {
    private final AnimationFactory factory = GeckoLibUtil.createFactory(this);

    public HologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 1.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .build();
    }

    abstract protected <E extends IAnimatable> PlayState predicate(AnimationEvent<E> event);
//        event.getController().setAnimation(new AnimationBuilder().addAnimation("idle"));
//        return PlayState.CONTINUE;

    @Override
    public void registerControllers(AnimationData data) {
        data.addAnimationController(new AnimationController(this, "controller",
                0, this::predicate));
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        return super.shouldRenderAtSqrDistance(pDistance);
    }

    @Override
    public AnimationFactory getFactory() { return factory; }
    @Override
    protected boolean isAffectedByFluids() { return false; }
    @Override
    public boolean isAffectedByPotions() { return false; }
    @Override
    public boolean isPushable() { return false; }
//    @Override
//    public boolean attackable() { return false; }
//    @Override
//    public boolean isInvulnerableTo(DamageSource pSource) {
//        return (pSource != DamageSource.OUT_OF_WORLD);
//    }
    @Override
    public boolean isPushedByFluid(FluidType type) { return false; }
    @Override
    public boolean fireImmune() { return true; }
}
