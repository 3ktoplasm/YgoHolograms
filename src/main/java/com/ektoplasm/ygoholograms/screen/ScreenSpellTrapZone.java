package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.SpellTrapZone;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageButton;

public class ScreenSpellTrapZone extends ScreenCardZone{
    public int xUpButton;
    public int yUpButton;
    public int xDownButton;
    public int yDownButton;

    public ImageButton upButton;
    public ImageButton downButton;

    public ScreenSpellTrapZone(SpellTrapZone zone, int xSlot, int ySlot) {
        super(zone, xSlot, ySlot);
        xUpButton = xSlot - 1;
        yUpButton = ySlot + 18;
        xDownButton = xSlot + 8;
        yDownButton = ySlot + 18;
    }

    @Override
    public void onButtonClicked(Button button) {
        if (button == upButton) {
            zone.setAndSyncBattlePosition(BattlePosition.UP_ATTACK);
        } else if (button == downButton) {
            zone.setAndSyncBattlePosition(BattlePosition.DOWN_ATTACK);
        }
    }
}
