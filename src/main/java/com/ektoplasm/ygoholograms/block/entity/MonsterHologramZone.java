package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;

public class MonsterHologramZone extends HologramZone {

    private boolean isMonsterSpawned = false;
    private UUID monsterUUID = null;

    public MonsterHologramZone(byte zoneId, BlockPos pos, float yRot) {
        super(zoneId, pos, yRot);
        this.setCardPosition(CardPosition.SET);
    }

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

    public void spawnEntities(ServerLevel level, CardHolder holder) {
        if (getCardPosition().isFaceUp) {
            EntityType<CardHologramEntity> cardEntityType = cardEntityTypeFromHolder(holder);
            CardHologramEntity cardEntity = spawnHere(cardEntityType, level, getCardYRot(), 0.0f);

            // Save card information in the card entity and sync it with client
            cardEntity.setHolder(holder);

            setCardUUID(cardEntity.getUUID());

            // Spawn corresponding monster model
            String name = simplifyName(holder.getCard().getName());
            if (YGO_MONSTERS.containsKey(name)) {
                setMonsterUUID(spawnHere((YGO_MONSTERS.get(name)).get(), level, yRot, 0.0f).getUUID());
                setMonsterSpawned(true);
            }
        } else {
            setCardUUID(spawnHere(CARD_BACK.get(), level, getCardYRot(), 0.0f).getUUID());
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
