package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.MonsterZone;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;

public class ScreenMonsterZone extends ScreenCardZone{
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

    public ScreenMonsterZone(MonsterZone zone, int xSlot, int ySlot) {
        super(zone, xSlot, ySlot);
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
        if (button == upAtkButton) {
            zone.setAndSyncBattlePosition(BattlePosition.UP_ATTACK);
        } else if (button == upDefButton) {
            zone.setAndSyncBattlePosition(BattlePosition.UP_DEFENSE);
        } else if (button == downAtkButton) {
            zone.setAndSyncBattlePosition(BattlePosition.DOWN_ATTACK);
        } else if (button == downDefButton) {
            zone.setAndSyncBattlePosition(BattlePosition.DOWN_DEFENSE);
        }
    }
}
