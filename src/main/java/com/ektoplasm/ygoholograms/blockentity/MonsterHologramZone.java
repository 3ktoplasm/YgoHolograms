package com.ektoplasm.ygoholograms.blockentity;

import com.ektoplasm.ygoholograms.entity.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.MonsterHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;

public class MonsterHologramZone extends HologramZone {

    private boolean isMonsterSpawned = false;
    private UUID monsterUUID = null;

    public MonsterHologramZone(byte zoneId, int row, int column, BlockPos masterPos, Direction masterDirection) {
        super(zoneId, row, column, masterPos, masterDirection);
        this.setCardPosition(CardPosition.SET);
    }

    public MonsterHologramZone(byte zoneId, int column, BlockPos masterPos, Direction masterDirection) {
        this(zoneId, 1, column, masterPos, masterDirection);
    }

//    public MonsterHologramZone(byte zoneId, BlockPos pos, float yRot) {
//        super(zoneId, pos, yRot);
//        this.setCardPosition(CardPosition.SET);
//    }

    public void setSummoned(boolean summoned) {
        super.setSummoned(summoned);
        if (!summoned) setMonsterSpawned(false);
    }

    public boolean isMonsterSpawned() {
        return isMonsterSpawned;
    }

    public void setMonsterSpawned(boolean monsterSpawned) {
        isMonsterSpawned = monsterSpawned;
        if (monsterSpawned) setSummoned(true);
    }

    public UUID getMonsterUUID() {
        return monsterUUID;
    }

    public void setMonsterUUID(UUID monsterUUID) {
        this.monsterUUID = monsterUUID;
    }

    @Override
    public boolean updateEntitiesWithCardPosition(ServerLevel serverLevel, CardHolder holder, CardPosition cardPosition) {
        CardPosition prevCardPosition = this.cardPosition;
        setCardPosition(cardPosition);
        Entity card;
        boolean change = false;
        if (isSummoned() && getCardUUID() != null && (card = serverLevel.getEntity(getCardUUID())) != null) {
            // If the card is flipped face-down
            if (prevCardPosition.isFaceUp && !cardPosition.isFaceUp) {
                if (isMonsterSpawned()) {
                    Entity monster;
                    if (getMonsterUUID() != null && (monster = serverLevel.getEntity(getMonsterUUID())) != null) {
                        monster.remove(Entity.RemovalReason.DISCARDED);
                    }
                    setMonsterSpawned(false);
                }
                card.remove(Entity.RemovalReason.DISCARDED);
                setSummoned(false);
            // If the card is flipped face-up
            } else if (!prevCardPosition.isFaceUp && cardPosition.isFaceUp) {
                card.remove(Entity.RemovalReason.DISCARDED);
                setSummoned(false);
            }
            change = updateEntities(serverLevel, holder);
            if (isSummoned()) {
                card.setYRot(getCardYRot());
                card.setYHeadRot(getCardYRot());
                card.setYBodyRot(getCardYRot());
            }
        } else {
            change = updateEntities(serverLevel, holder);
        }
        return change || prevCardPosition != cardPosition;
    }

    @Override
    public void killEntities(ServerLevel level) {
        super.killEntities(level);
        Entity monster;
        if ((monster = level.getEntity(monsterUUID)) != null) {
            monster.kill();
        }
    }

    public float getCardYRot() {
        return yRot - (cardPosition.isStraight ? 0.0f : 90.0f);
    }

    public void spawnEntities(ServerLevel level, CardHolder holder) {
        if (getCardPosition().isFaceUp) {
            // Spawn card
            CardHologramEntity cardEntity = spawnHere(YGO_CARD.get(), level, getCardYRot(), 0.0f);
            setCardUUID(cardEntity.getUUID());
            cardEntity.setHolder(holder); // Save card information in the card entity and sync it with client

            // Spawn monster
            MonsterHologramEntity monsterEntity = spawnHere(YGO_MONSTER.get(), level, yRot, 0.0f);
            setMonsterUUID(monsterEntity.getUUID());
            monsterEntity.setHolder(holder);
            setMonsterSpawned(true);

        } else {
            setCardUUID(spawnHere(YGO_CARD.get(), level, getCardYRot(), 0.0f).getUUID());
        }
        setSummoned(true);
    }

    @Override
    public void saveAdditional(@NotNull CompoundTag pTag) {
        super.saveAdditional(pTag);
        pTag.putBoolean(zoneId + "isMonsterSpawned", isMonsterSpawned);
        if (isMonsterSpawned && monsterUUID != null) {
            pTag.putUUID(zoneId + "monsterUUID", monsterUUID);
        }
    }

    @Override
    public void load(@NotNull CompoundTag pTag) {
        super.load(pTag);
        setMonsterSpawned(pTag.getBoolean(zoneId + "isMonsterSpawned"));
        if (isMonsterSpawned) {
            setMonsterUUID(pTag.getUUID(zoneId + "monsterUUID"));
        }
    }
}
