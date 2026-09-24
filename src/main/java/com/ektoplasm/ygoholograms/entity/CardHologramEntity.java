package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.Config;
import com.ektoplasm.ygoholograms.resources.ResourceProvider;
import com.ektoplasm.ygoholograms.YGOHolograms;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.*;
import net.minecraft.resources.ResourceLocation;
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

    public CardHologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel, boolean isVertical) {
        super(pEntityType, pLevel);
        this.isVertical = isVertical;
    }
    public CardHologramEntity(EntityType<? extends Mob> pEntityType, Level pLevel) {
        this(pEntityType, pLevel, false);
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
            if (ResourceProvider.cardHasTexture(holder.getImageName()) && Config.useSpecCardTextures) {
                return ResourceProvider.getCardTexture(holder.getImageName());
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
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "textures/card/layout/" + textureName + ".png");
    }
}
