package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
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
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.TRAP_CARD;

public abstract class CardZone {
    protected int zoneId;
    protected BlockPos pos;
    protected HologramProjectorEntity blockEntity;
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

    public CardZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity) {//, int xSlot, int ySlot) {
        this.zoneId = zoneId;
        this.pos = pos;
        this.blockEntity = blockEntity;
        this.yRot = blockEntity.getBlockState().getValue(FACING).toYRot();
    }

    public BattlePosition getBattlePosition() {
        return battlePosition;
    }

    public abstract void setBattlePosition(BattlePosition battlePosition);

    public void setAndSyncBattlePosition(BattlePosition battlePosition) {
        setBattlePosition(battlePosition);
        YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                new HologramProjectorMessages.ChangeBattlePosition(blockEntity.getBlockPos(), zoneId, battlePosition));
    }

    public boolean isSummoned() {
        return isSummoned;
    }

    public void setSummoned(boolean summoned) {
        isSummoned = summoned;
        this.blockEntity.setChanged();
    }

    public int getZoneId() {
        return zoneId;
    }

    public UUID getCardUUID() {
        return cardUUID;
    }

    public void setCardUUID(UUID cardUUID) {
        this.cardUUID = cardUUID;
        this.blockEntity.setChanged();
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

    public void syncEntitiesWithItem(ServerLevel level) {
        ItemStack itemstack = blockEntity.getItemHandler().getStackInSlot(this.zoneId);
        if (!isSummoned) {
            if (itemstack.getItem() instanceof CardItem item) {
                CardHolder holder = item.getCardHolder(itemstack);
                spawnEntities(level, holder);
                cardHolderId = holder.getCard().getId();
            }
        } else {
            if (itemstack.isEmpty()) {
                killEntities(level);
            } else if (itemstack.getItem() instanceof CardItem item) {
                CardHolder holder = item.getCardHolder(itemstack);
                // If entities are already summoned but the card item has changed, update entities
                if (cardHolderId != holder.getCard().getId()) {
                    killEntities(level);
                    spawnEntities(level, holder);
                    cardHolderId = holder.getCard().getId();
                }
            }
        }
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
            entity.moveTo(pos, yRot, xRot);
            if (entity instanceof Mob mob) {
                mob.yHeadRot = mob.getYRot();
                mob.yBodyRot = mob.getYRot();
            }
            level.addFreshEntityWithPassengers(entity);
        }
        return entity;
    }
}
