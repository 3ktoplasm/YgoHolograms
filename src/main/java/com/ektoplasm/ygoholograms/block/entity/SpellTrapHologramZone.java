package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;

import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;


public class SpellTrapHologramZone extends HologramZone {


    public SpellTrapHologramZone(byte zoneId, BlockPos pos, float yRot) {
        super(zoneId, pos, yRot);
        this.setBattlePosition(BattlePosition.DOWN_ATTACK);
    }

    @Override
    public void updateEntitiesAndSetBattlePosition(ServerLevel serverLevel, BattlePosition battlePosition, ItemStack itemStack) {
        BattlePosition prevBattlePosition = this.battlePosition;
        setBattlePosition(battlePosition);
        Entity card;
        if ((card = serverLevel.getEntity(getCardUUID())) != null) {
            if ((prevBattlePosition.isFaceUp() && battlePosition.isFaceDown()) || (prevBattlePosition.isFaceDown() && battlePosition.isFaceUp())) {
                card.remove(Entity.RemovalReason.DISCARDED);
                setSummoned(false);
            }
            updateEntitiesWithItem(serverLevel, itemStack);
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
