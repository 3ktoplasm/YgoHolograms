package com.ektoplasm.ygoholograms.block.hologramprojector;

import com.ektoplasm.ygoholograms.zones.SpellTrapHologramZone;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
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
        CardPosition cardPosition = CardPosition.FD;
        if (button == upButton) {
            cardPosition = CardPosition.ATK;
        } else if (button == downButton) {
            cardPosition = CardPosition.FD;
        }
        zone.setCardPosition(cardPosition);
        syncBattlePosition(cardPosition);
    }
}
