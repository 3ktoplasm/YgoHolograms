package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;


public class SpellTrapHologramZone extends HologramZone {


    public SpellTrapHologramZone(byte zoneId, BlockPos pos, float yRot) {
        super(zoneId, pos, yRot);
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
            EntityType<CardHologramEntity> cardEntityType = VerticalCardEntityTypeFromHolder(holder);
            CardHologramEntity cardEntity = spawnHere(cardEntityType, level, yRot, 0.0f);
            cardEntity.setHolder(holder);
            setCardUUID(cardEntity.getUUID());
        } else {
            setCardUUID(spawnHere(CARD_BACK.get(), level, yRot, 0.0f).getUUID());
        }
        setSummoned(true);
    }
}
