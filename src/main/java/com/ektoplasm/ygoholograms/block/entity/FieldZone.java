package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;

public class FieldZone extends CardZone {
    public FieldZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity, int xSlot, int ySlot) {
        super(zoneId, pos, blockEntity, xSlot, ySlot);
        this.yRot = blockEntity.getBlockState().getValue(FACING).getClockWise().toYRot();
        this.battlePosition = BattlePosition.UP_ATTACK;
    }

    @Override
    public void setBattlePosition(BattlePosition battlePosition) {
    }

    @Override
    public void spawnEntities(ServerLevel level, CardHolder holder) {
        EntityType<CardHologramEntity> cardEntityType = VerticalCardEntityTypeFromHolder(holder);
        CardHologramEntity cardEntity = spawnHere(cardEntityType, level, yRot, 0.0f);
        cardEntity.setHolder(holder);
        setCardUUID(cardEntity.getUUID());
        setSummoned(true);
    }
}
