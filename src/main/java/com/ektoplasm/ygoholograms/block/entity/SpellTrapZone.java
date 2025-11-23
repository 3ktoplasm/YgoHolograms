package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;


public class SpellTrapZone extends CardZone {


    public SpellTrapZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity) {
        super(zoneId, pos, blockEntity);
        this.setBattlePosition(BattlePosition.DOWN_ATTACK);
    }

    @Override
    public void setBattlePosition(BattlePosition battlePosition) {
        BattlePosition prevBattlePosition = this.battlePosition;
        this.battlePosition = battlePosition;
        this.blockEntity.setChanged();
        if (blockEntity.getLevel() != null && !blockEntity.getLevel().isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) blockEntity.getLevel();
            Entity card;
            if ((card = serverLevel.getEntity(getCardUUID())) != null) {
                if ((prevBattlePosition.isFaceUp() && battlePosition.isFaceDown()) || (prevBattlePosition.isFaceDown() && battlePosition.isFaceUp())) {
                    card.remove(Entity.RemovalReason.DISCARDED);
                    setSummoned(false);
                }
                syncEntitiesWithItem(serverLevel);
            }
        }
    }

    @Override
    public void spawnEntities(ServerLevel level, CardHolder holder) {
        if (getBattlePosition().isFaceUp()) {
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
