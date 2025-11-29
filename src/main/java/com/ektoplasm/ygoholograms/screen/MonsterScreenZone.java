package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.MonsterHologramZone;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.core.BlockPos;

public class MonsterScreenZone extends ScreenZone {
    public int xUpAtkButton;
    public int yUpAtkButton;
    public int xUpDefButton;
    public int yUpDefButton;
    public int xDownAtkButton;
    public int yDownAtkButton;
    public int xDownDefButton;
    public int yDownDefButton;

    public ImageButton upAtkButton;
    public ImageButton upDefButton;
    public ImageButton downAtkButton;
    public ImageButton downDefButton;

    public MonsterScreenZone(MonsterHologramZone zone, int xSlot, int ySlot, BlockPos blockEntityPos) {
        super(zone, xSlot, ySlot, blockEntityPos);
        xUpAtkButton = xSlot - 1;
        yUpAtkButton = ySlot - 11;
        xUpDefButton = xSlot + 8;
        yUpDefButton = ySlot - 11;
        xDownAtkButton = xSlot - 1;
        yDownAtkButton = ySlot - 20;
        xDownDefButton = xSlot + 8;
        yDownDefButton = ySlot - 20;
    }

    @Override
    public void onButtonClicked(Button button) {
        BattlePosition battlePosition = BattlePosition.DOWN_ATTACK;
        if (button == upAtkButton) {
            battlePosition = BattlePosition.UP_ATTACK;
        } else if (button == upDefButton) {
            battlePosition = BattlePosition.UP_DEFENSE;
        } else if (button == downAtkButton) {
            battlePosition = BattlePosition.DOWN_ATTACK;
        } else if (button == downDefButton) {
            battlePosition = BattlePosition.DOWN_DEFENSE;
        }
        zone.setBattlePosition(battlePosition);
        syncBattlePosition(battlePosition);
    }
}
