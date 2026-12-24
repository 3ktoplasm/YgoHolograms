package com.ektoplasm.ygoholograms.zones;

import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import de.cas_ual_ty.ydm.duel.playfield.ZoneOwner;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Class that manages the holograms (entities) to spawn in a specific field zone in the 3D world.
 */

public abstract class HologramZone {
    protected final byte zoneId;

    // A zone's position in the 3D world is determined by its row and column in the playfield,
    // the position and direction of the "master" block i.e. the block that controls the whole duel (typically the HoloDuelBlock),
    // and which player's side the zone is on.
    // We only refer to the "master player" i.e. the player that is on the side that the master block is on.

    // Row numbering starts from the extra monster zones:
    // 0 -> extra monster zones, 1 -> monster and field zones, 2 -> spell&trap zones
    // Column numbering starts from the rightmost part of the playfield from the point of view of the player whose side the zone is on.
    // This follows the order in which zones occur in the default PlayField object.
    //   5   4   3   2   1   0
    //         ┏━━━┓   ┏━━━┓
    //         ┃   ┃   ┃   ┃      0
    // ┏━━━┳━━━╋━━━╋━━━╋━━━╋━━━┓
    // ┃   ┃   ┃   ┃   ┃   ┃   ┃  1
    // ┗━━━╋━━━╋━━━╋━━━╋━━━╋━━━┫
    //     ┃   ┃   ┃   ┃   ┃   ┃  2
    //     ┗━━━┻━━━┻━━━┻━━━┻━━━┛
    protected int row;
    protected int column;
    protected BlockPos masterPos; // Position of the master block
    protected Direction masterDirection; // Direction that the master block faces
    // Player x's monster, spell&trap, and field zones are treated as "on player x's side" and by convention,
    // extra monster zones are treated as "on player 1's side".
    protected boolean onMasterSide = true;
    // Player x's monster, spell&trap, and field zones are also treated as "owned by player x" but now,
    // an extra monster zone is owned by the player who currently controls a monster in that zone.
    // This information only controls the orientation of the hologram(s) in the zone.
    protected boolean ownedByMasterPlayer = true;

    public ZoneOwner playerSide = ZoneOwner.NONE; // Player's side the zone is on.
    protected byte pfId; // Corresponding PlayField id when there is such an object.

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

    public ZoneOwner getPlayerSide() {
        return playerSide;
    }

    public void setPlayerSide(ZoneOwner playerSide) {
        this.playerSide = playerSide;
    }

    public static BlockPos toGroundLevel(Level world, BlockPos pos) {
        if (world.getBlockState(pos).getMaterial().blocksMotion()) {
            while (pos.getY() < world.getMaxBuildHeight() && world.getBlockState(pos).getMaterial().blocksMotion()) {
                pos = pos.above();
            }
            return pos;
        } else {
            while (pos.getY() > world.getMinBuildHeight() && !world.getBlockState(pos).getMaterial().blocksMotion()) {
                pos = pos.below();
            }
            return pos.above();
        }
    }

    private BlockPos computePos() {
        int delta = 3 * (isOnMasterSide() ? -1: 1);
        Vec3i frontalDisplacement = masterDirection.getNormal().multiply(9 + row * delta);
        Vec3i lateralDisplacement = masterDirection.getCounterClockWise().getNormal().multiply(- delta * (column - 2));
        return masterPos.offset(frontalDisplacement).offset(lateralDisplacement);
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
            entity.moveTo(toGroundLevel(level, getPos()), yRot, xRot);
            if (entity instanceof Mob mob) {
                mob.yHeadRot = mob.getYRot();
                mob.yBodyRot = mob.getYRot();
            }
            level.addFreshEntityWithPassengers(entity);
        }
        return entity;
    }
}
