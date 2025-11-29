package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.SpellTrapHologramZone;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.core.BlockPos;

public class SpellTrapScreenZone extends ScreenZone {
    public int xUpButton;
    public int yUpButton;
    public int xDownButton;
    public int yDownButton;

    public ImageButton upButton;
    public ImageButton downButton;

    public SpellTrapScreenZone(SpellTrapHologramZone zone, int xSlot, int ySlot, BlockPos blockEntityPos) {
        super(zone, xSlot, ySlot, blockEntityPos);
        xUpButton = xSlot - 1;
        yUpButton = ySlot + 18;
        xDownButton = xSlot + 8;
        yDownButton = ySlot + 18;
    }

    @Override
    public void onButtonClicked(Button button) {
        BattlePosition battlePosition = BattlePosition.DOWN_ATTACK;
        if (button == upButton) {
            battlePosition = BattlePosition.UP_ATTACK;
        } else if (button == downButton) {
            battlePosition = BattlePosition.DOWN_ATTACK;
        }
        zone.setBattlePosition(battlePosition);
        syncBattlePosition(battlePosition);
    }
}
