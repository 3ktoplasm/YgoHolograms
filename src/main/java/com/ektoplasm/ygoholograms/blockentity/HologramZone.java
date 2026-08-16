package com.ektoplasm.ygoholograms.blockentity;

import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public abstract class HologramZone {
    protected final byte zoneId;
    protected int row;
    protected int column;
    protected BlockPos masterPos;
    protected Direction masterDirection;
    protected boolean onMasterSide = true;
    protected boolean ownedByMasterPlayer = true;

    protected byte pfId;

    protected float yRot;
    protected BlockPos pos;
    protected boolean isSummoned = false;
    protected CardPosition cardPosition;
    protected UUID cardUUID = null;
    protected long cardHolderId;

    public HologramZone(byte zoneId, int row, int column, BlockPos masterPos, Direction masterDirection) {
        this.zoneId = zoneId;
        this.row = row;
        this.column = column;
        this.masterPos = masterPos;
        this.masterDirection = masterDirection;
        updatePosAndYRot();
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

    public boolean isOnMasterSide() { return onMasterSide; }

    public void setOnMasterSide(boolean onMasterSide) { this.onMasterSide = onMasterSide; }

    public boolean isOwnedByMasterPlayer() { return ownedByMasterPlayer; }

    public void setOwnedByMasterPlayer(boolean ownedByMasterPlayer) { this.ownedByMasterPlayer = ownedByMasterPlayer; }

    public byte getPfId() { return pfId; }

    public void setPfId(byte pfId) { this.pfId = pfId; }

    private BlockPos computePos() {
        int delta = 3 * (isOnMasterSide() ? -1: 1);
        Vec3i frontalDisplacement = masterDirection.getNormal().multiply(9 + row * delta);
        Vec3i lateralDisplacement = masterDirection.getCounterClockWise().getNormal().multiply(- delta * (column - 2));
        Vec3i verticalDisplacement = Direction.DOWN.getNormal().multiply(3);
        return masterPos.offset(frontalDisplacement).offset(lateralDisplacement).offset(verticalDisplacement);
    }

    public void updatePosAndYRot() {
        setPos(computePos());
        setyRot(isOwnedByMasterPlayer()? masterDirection.toYRot() : masterDirection.getOpposite().toYRot());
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
