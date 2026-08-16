package com.ektoplasm.ygoholograms.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class ExtraMonsterHologramZone extends MonsterHologramZone {
    public ExtraMonsterHologramZone(byte zoneId, int column, BlockPos masterPos, Direction masterDirection) {
        super(zoneId, 0, column, masterPos, masterDirection);
    }
}
