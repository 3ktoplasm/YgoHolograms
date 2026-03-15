package com.ektoplasm.ygoholograms.entity.custom;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.clientutil.YGOHResourcePack;
import de.cas_ual_ty.ydm.YdmDatabase;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.*;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;

public class CardHologramEntity extends HologramEntity{
    private boolean isVertical;

    public static final EntityDataAccessor<CompoundTag> holderNbtAccessor = SynchedEntityData.defineId(CardHologramEntity.class, EntityDataSerializers.COMPOUND_TAG);

    public CardHologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel, boolean isVertical) {
        super(pEntityType, pLevel);
        this.isVertical = isVertical;
    }
    public CardHologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel) {
        this(pEntityType, pLevel, false);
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

    @Override
    protected <E extends IAnimatable> PlayState predicate(AnimationEvent<E> event) {
        return PlayState.CONTINUE;
    }

    public static double isLookingAtMe(CardHologramEntity cardEntity, Player player, double yOffset) {
        Vec3 vec31 = new Vec3(cardEntity.getX() - player.getX(), cardEntity.getY() + yOffset - player.getEyeY(), cardEntity.getZ() - player.getZ());
        Vec3 vec3 = player.getViewVector(1.0F).normalize();
        double d0 = vec31.length();
        vec31 = vec31.normalize();
        double d1 = vec3.dot(vec31);
        return player.hasLineOfSight(cardEntity) ? d1 + 0.02D / d0 : 0.0D;
    }

    public double isLookingAtMe(Player player) {
        if (isVertical) {
            return isLookingAtMe(this, player, 1.5D);
        } else {
            return isLookingAtMe(this, player, 0.0D);
        }
    }

    public ResourceLocation getTextureResource() {
        String textureName;
        CardHolder holder = getHolder();
        Properties card = holder.getCard();
        if (card == null || card.getName() == "") {
            textureName = "card_back";
        } else {
            ResourceLocation resource = ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, YGOHResourcePack.PATH_RELATIVE + holder.getImageName() + ".png");
            ResourceManager manager = Minecraft.getInstance().getResourceManager();
            if (manager.getResource(resource).isPresent()) {
                return resource;
//            String name = Utils.simplifyName(card.getName());
//            if (CardTextures.hasTexture(name)) {
//                return name;
            } else {
                if (card.getIsMonster() && card instanceof MonsterProperties monsterCard) {
                    if (monsterCard.isPendulum) {
                        if (monsterCard.getMonsterType() == null && !monsterCard.hasEffect) {
                            textureName = "pendulum_normal_monster_card";
                        } else if (monsterCard.getMonsterType() == null && monsterCard.hasEffect) {
                            textureName = "pendulum_effect_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.FUSION) {
                            textureName = "pendulum_fusion_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.RITUAL) {
                            textureName = "pendulum_ritual_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.SYNCHRO) {
                            textureName = "pendulum_synchro_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.XYZ) {
                            textureName = "pendulum_xyz_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.LINK) {
                            textureName = "pendulum_link_monster_card";
                        } else
                            textureName = "pendulum_normal_monster_card";
                    } else {
                        if (monsterCard.getMonsterType() == null && !monsterCard.hasEffect) {
                            textureName = "normal_monster_card";
                        } else if (monsterCard.getMonsterType() == null && monsterCard.hasEffect) {
                            textureName = "effect_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.FUSION) {
                            textureName = "fusion_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.RITUAL) {
                            textureName = "ritual_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.SYNCHRO) {
                            textureName = "synchro_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.XYZ) {
                            textureName = "xyz_monster_card";
                        } else if (monsterCard.getMonsterType() == MonsterType.LINK) {
                            textureName = "link_monster_card";
                        } else
                            textureName = "normal_monster_card";
                    }
                } else if (card.getIsSpell() && card instanceof SpellProperties) {
                    textureName = "spell_card";
                } else if (card.getIsTrap() && card instanceof TrapProperties) {
                    textureName = "trap_card";
                } else
                    textureName = "card_back";
            }
        }
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "textures/entity/card/layout/" + textureName + ".png");
    }
}
