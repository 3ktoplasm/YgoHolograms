package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.CardItem;
import de.cas_ual_ty.ydm.card.properties.MonsterProperties;
import de.cas_ual_ty.ydm.card.properties.MonsterType;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.TRAP_CARD;

public abstract class HologramZone {
    protected final byte zoneId;
    protected BlockPos pos;
    protected float yRot;

    protected boolean isSummoned = false;
    protected BattlePosition battlePosition;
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

    public BattlePosition getBattlePosition() {
        return battlePosition;
    }

    public void setBattlePosition(BattlePosition battlePosition) {
        this.battlePosition = battlePosition;
    }

    public abstract void updateEntitiesAndSetBattlePosition(ServerLevel serverLevel, BattlePosition battlePosition, ItemStack itemStack);

    public boolean isSummoned() {
        return isSummoned;
    }

    public void setSummoned(boolean summoned) {
        isSummoned = summoned;
    }

    public int getZoneId() {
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

    public void saveAdditional(@NotNull CompoundTag pTag) {
        pTag.putBoolean(zoneId + "isSummoned", isSummoned);
        pTag.putInt(zoneId + "battlePosition", battlePosition.ordinal());
        if (isSummoned && cardUUID != null) {
            pTag.putUUID(zoneId + "cardUUID", cardUUID);
        }
    }
    public void load(@NotNull CompoundTag pTag) {
        setSummoned(pTag.getBoolean(zoneId + "isSummoned"));
        setBattlePosition(BattlePosition.fromOrdinal(pTag.getInt(zoneId + "battlePosition")));
        if (isSummoned) {
            setCardUUID(pTag.getUUID(zoneId + "cardUUID"));
        }
    }

    // Return true if this function actually changed something
    public boolean updateEntitiesWithItem(ServerLevel serverLevel, ItemStack itemstack) {
//        ItemStack itemstack = blockEntity.getItemHandler().getStackInSlot(this.zoneId);
        if (!isSummoned) {
            if (itemstack.getItem() instanceof CardItem item) {
                CardHolder holder = item.getCardHolder(itemstack);
                spawnEntities(serverLevel, holder);
                cardHolderId = holder.getCard().getId();
                return true;
            }
        } else {
            if (itemstack.isEmpty()) {
                killEntities(serverLevel);
                return true;
            } else if (itemstack.getItem() instanceof CardItem item) {
                CardHolder holder = item.getCardHolder(itemstack);
                // If entities are already summoned but the card item has changed, update entities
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
        if ((card = level.getEntity(cardUUID)) != null) {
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
