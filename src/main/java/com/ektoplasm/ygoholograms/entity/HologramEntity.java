package com.ektoplasm.ygoholograms.entity;

import de.cas_ual_ty.ydm.YdmDatabase;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.Properties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidType;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.core.manager.AnimationFactory;
import software.bernie.geckolib3.util.GeckoLibUtil;

/**
 * Generic class for hologram entities.
 * They are basically statues that are not pushable, are killable in one hit, and are immune to everything else.
 */

abstract public class HologramEntity extends Mob implements IAnimatable {
    private final AnimationFactory factory = GeckoLibUtil.createFactory(this);

    public static final EntityDataAccessor<CompoundTag> holderNbtAccessor = SynchedEntityData.defineId(HologramEntity.class, EntityDataSerializers.COMPOUND_TAG);

    public HologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        setPersistenceRequired();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(holderNbtAccessor, new CompoundTag());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.merge(entityData.get(holderNbtAccessor));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        entityData.set(holderNbtAccessor, pCompound);
    }

    public static CardHolder readHolderFromNBT(CompoundTag nbt) {
        Properties card = YdmDatabase.PROPERTIES_LIST.get(nbt.getLong("card_id"));
        if (card == null) {
            card = Properties.DUMMY;
        }

        byte imageIndex = nbt.getByte("image_index");
        String rarity = nbt.getString("rarity");
        String code = nbt.getString("code");
        return new CardHolder(card, imageIndex, rarity, code);
    }

    public static void writeHolderToNBT(CardHolder holder, CompoundTag nbt) {
        if (holder.getCard() != Properties.DUMMY) {
            nbt.putLong("card_id", holder.getCard().getId());
        }

        nbt.putByte("image_index", holder.imageIndex);
        nbt.putString("rarity", holder.rarity);
        nbt.putString("code", holder.code);
    }

    public void setHolder(CardHolder holder) {
        CompoundTag holderNbt = new CompoundTag();
        writeHolderToNBT(holder, holderNbt);
        entityData.set(CardHologramEntity.holderNbtAccessor, holderNbt);
    }

    public CardHolder getHolder() {
        return readHolderFromNBT(getEntityData().get(holderNbtAccessor));
    }

    public static AttributeSupplier setAttributes() {
        return Monster.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 1.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .build();
    }

    abstract protected <E extends IAnimatable> PlayState predicate(AnimationEvent<E> event);

    @Override
    public void registerControllers(AnimationData data) {
        data.addAnimationController(new AnimationController(this, "controller",
                0, this::predicate));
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
    @Override
    public boolean isInvulnerableTo(DamageSource pSource) {
        return (pSource == DamageSource.FALL || pSource == DamageSource.DROWN || pSource == DamageSource.LAVA || pSource == DamageSource.IN_FIRE);
//                && !pSource.getMsgId().equals("player"));
    }
    @Override
    public boolean isPushedByFluid(FluidType type) { return false; }
    @Override
    public boolean fireImmune() { return true; }
}
