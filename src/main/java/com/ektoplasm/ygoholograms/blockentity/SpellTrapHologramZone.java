package com.ektoplasm.ygoholograms.blockentity;

import com.ektoplasm.ygoholograms.entity.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;


public class SpellTrapHologramZone extends HologramZone {


    public SpellTrapHologramZone(byte zoneId, int row, int column, BlockPos masterPos, Direction masterDirection) {
        super(zoneId, row, column, masterPos, masterDirection);
        this.setCardPosition(CardPosition.FD);
    }

    public SpellTrapHologramZone(byte zoneId, int column, BlockPos masterPos, Direction masterDirection) {
        super(zoneId, 2, column, masterPos, masterDirection);
        this.setCardPosition(CardPosition.FD);
    }

    @Override
    public boolean updateEntitiesWithCardPosition(ServerLevel serverLevel, CardHolder holder, CardPosition cardPosition) {
        CardPosition prevCardPosition = this.cardPosition;
        setCardPosition(cardPosition);
        Entity card;
        if (isSummoned && getCardUUID() != null && (card = serverLevel.getEntity(getCardUUID())) != null) {
            // If the card is flipped
            if ((prevCardPosition.isFaceUp && !cardPosition.isFaceUp) || (!prevCardPosition.isFaceUp && cardPosition.isFaceUp)) {
                card.remove(Entity.RemovalReason.DISCARDED);
                setSummoned(false);
            }
        }
        return updateEntities(serverLevel, holder);
    }

    @Override
    public void spawnEntities(ServerLevel level, CardHolder holder) {
        if (getCardPosition().isFaceUp) {
            EntityType<CardHologramEntity> cardEntityType = YGO_CARD_VERTICAL.get();
            CardHologramEntity cardEntity = spawnHere(cardEntityType, level, yRot, 0.0f);
            cardEntity.setHolder(holder);
            setCardUUID(cardEntity.getUUID());
        } else {
            setCardUUID(spawnHere(YGO_CARD.get(), level, yRot, 0.0f).getUUID());
        }
        setSummoned(true);
    }
}
