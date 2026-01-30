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

    // This function converts the original name of a card (with uppercase letters, spaces, and special symbols)
    // into the corresponding name used in the texture/geo/animation files (which must be compliant with the
    // restrictions on the naming of such resources i.e. only lowercase alphanumeric symbols and underscore).
    public static String simplifyName(String name) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            int codePoint = name.codePointAt(i);
            if (Character.isAlphabetic(codePoint) || Character.isDigit(codePoint)) {
                sb.append(Character.toLowerCase(name.charAt(i)));
            } else {
                sb.append('_');
            }
        }
        return sb.toString();
    }

    protected static EntityType<CardHologramEntity> cardEntityTypeFromHolder(CardHolder holder) {
        // If specific texture for this card exists, take it
        String name = simplifyName(holder.getCard().getName());
        if (YGO_CARDS.containsKey(name)) {
            return YGO_CARDS.get(name).get();
        }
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
        // If specific texture for this card exists, take it
        String name = simplifyName(holder.getCard().getName());
        if (YGO_CARDS_VERTICAL.containsKey(name)) {
            return YGO_CARDS_VERTICAL.get(name).get();
        }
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
