package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;

public class FieldHologramZone extends SpellTrapHologramZone {
    public FieldHologramZone(byte zoneId, BlockPos pos, float yRot) {
        super(zoneId, pos, yRot);
        this.cardPosition = CardPosition.ATK;
    }

//    @Override
//    public void updateEntitiesAndSetCardPosition(ServerLevel serverLevel, CardPosition cardPosition, CardHolder holder) {
//        setCardPosition(cardPosition);
//        updateEntitiesWithHolder(serverLevel, holder);
//    }
//
//    @Override
//    public void spawnEntities(ServerLevel level, CardHolder holder) {
//        EntityType<CardHologramEntity> cardEntityType = VerticalCardEntityTypeFromHolder(holder);
//        CardHologramEntity cardEntity = spawnHere(cardEntityType, level, yRot, 0.0f);
//        cardEntity.setHolder(holder);
//        setCardUUID(cardEntity.getUUID());
//        setSummoned(true);
//    }
}
