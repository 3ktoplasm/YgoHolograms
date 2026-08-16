package com.ektoplasm.ygoholograms.blockentity;

import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class FieldHologramZone extends SpellTrapHologramZone {
    public FieldHologramZone(byte zoneId, int column, BlockPos masterPos, Direction masterDirection) {
        super(zoneId, 1, column, masterPos, masterDirection);
        this.cardPosition = CardPosition.ATK;
    }
}
