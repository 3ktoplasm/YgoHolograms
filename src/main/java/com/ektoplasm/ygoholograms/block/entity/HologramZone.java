package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.MonsterProperties;
import de.cas_ual_ty.ydm.card.properties.MonsterType;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.TRAP_CARD;

public abstract class HologramZone {
    protected final byte zoneId;
    protected BlockPos pos;
    protected float yRot;

    protected boolean isSummoned = false;
    protected CardPosition cardPosition;
    protected UUID cardUUID = null;
    protected long cardHolderId;

    protected static EntityType<CardHologramEntity> cardEntityTypeFromHolder(CardHolder holder) {
        EntityType<CardHologramEntity> cardEntityType = NORMAL_MONSTER_CARD.get();
        if (holder.getCard().getIsMonster() && holder.getCard() instanceof MonsterProperties properties) {
            if (properties.getMonsterType() == null && properties.hasEffect) {
                cardEntityType = EFFECT_MONSTER_CARD.get();
            } else if (properties.getMonsterType() == MonsterType.FUSION) {
                cardEntityType = FUSION_MONSTER_CARD.get();
            } else if (properties.getMonsterType() == MonsterType.RITUAL) {
                cardEntityType = RITUAL_MONSTER_CARD.get();
            }
        } else {
            if (holder.getCard().getIsSpell()) {
                cardEntityType = SPELL_CARD.get();
            } else if (holder.getCard().getIsTrap()) {
                cardEntityType = TRAP_CARD.get();
            }
        }
        return cardEntityType;
    }

    protected static EntityType<CardHologramEntity> VerticalCardEntityTypeFromHolder(CardHolder holder) {
        EntityType<CardHologramEntity> cardEntityType = NORMAL_MONSTER_CARD_VERTICAL.get();
        if (holder.getCard().getIsSpell()) {
            cardEntityType = SPELL_CARD_VERTICAL.get();
        } else if (holder.getCard().getIsTrap()) {
            cardEntityType = TRAP_CARD_VERTICAL.get();
        }
        return cardEntityType;
    }

    public HologramZone(byte zoneId, BlockPos pos, float yRot) {
        this.zoneId = zoneId;
        this.pos = pos;
        this.yRot = yRot;
    }

    public CardPosition getCardPosition() {
        return cardPosition;
    }

    public void setCardPosition(CardPosition cardPosition) {
        this.cardPosition = cardPosition;
    }

    public boolean isSummoned() {
        return isSummoned;
    }

    public void setSummoned(boolean summoned) {
        isSummoned = summoned;
    }

    public byte getZoneId() {
        return zoneId;
    }

    public UUID getCardUUID() {
        return cardUUID;
    }

    public void setCardUUID(UUID cardUUID) {
        this.cardUUID = cardUUID;
    }

    public BlockPos getPos() {
        return pos;
    }

    public void setPos(BlockPos pos) {
        this.pos = pos;
    }

    public float getyRot() {
        return yRot;
    }

    public void setyRot(float yRot) {
        this.yRot = yRot;
    }

    public void saveAdditional(@NotNull CompoundTag pTag) {
        pTag.putBoolean(zoneId + "isSummoned", isSummoned);
        pTag.putByte(zoneId + "cardPosition", cardPosition.getIndex());
        if (isSummoned && cardUUID != null) {
            pTag.putUUID(zoneId + "cardUUID", cardUUID);
        }
    }
    public void load(@NotNull CompoundTag pTag) {
        setSummoned(pTag.getBoolean(zoneId + "isSummoned"));
        setCardPosition(CardPosition.getFromIndex(pTag.getByte(zoneId + "cardPosition")));
        if (isSummoned) {
            setCardUUID(pTag.getUUID(zoneId + "cardUUID"));
        }
    }

    // Return true if this function actually changed something
    public abstract boolean updateEntitiesWithCardPosition(ServerLevel serverLevel, CardHolder holder, CardPosition battlePosition);

    // Return true if this function actually changed something
    public boolean updateEntities(ServerLevel serverLevel, CardHolder holder) {
        if (!isSummoned()) {
            if (holder != null) {
                spawnEntities(serverLevel, holder);
                cardHolderId = holder.getCard().getId();
                return true;
            }
        } else {
            if (holder == null) {
                killEntities(serverLevel);
                return true;
            } else {
                // If entities are already summoned but the card holder has changed, update entities
                if (cardHolderId != holder.getCard().getId()) {
                    killEntities(serverLevel);
                    spawnEntities(serverLevel, holder);
                    cardHolderId = holder.getCard().getId();
                    return true;
                }
            }
        }
        return false;
    }

    public void killEntities(ServerLevel level) {
        Entity card;
        if (isSummoned() && getCardUUID() != null && (card = level.getEntity(getCardUUID())) != null) {
            card.remove(Entity.RemovalReason.DISCARDED);
        }
        setSummoned(false);
    }

    public abstract void spawnEntities(ServerLevel level, CardHolder holder);

    public <T extends Entity> T spawnHere(EntityType<T> entityType, ServerLevel level, float yRot, float xRot) {
        T entity = entityType.create(level);
        if (entity != null) {
            entity.moveTo(getPos(), yRot, xRot);
            if (entity instanceof Mob mob) {
                mob.yHeadRot = mob.getYRot();
                mob.yBodyRot = mob.getYRot();
            }
            level.addFreshEntityWithPassengers(entity);
        }
        return entity;
    }
}
