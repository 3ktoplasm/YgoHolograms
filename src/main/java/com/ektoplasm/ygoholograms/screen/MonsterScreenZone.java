package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.MonsterHologramZone;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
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
        CardPosition cardPosition = CardPosition.FD;
        if (button == upAtkButton) {
            cardPosition = CardPosition.ATK;
        } else if (button == upDefButton) {
            cardPosition = CardPosition.DEF;
        } else if (button == downAtkButton) {
            cardPosition = CardPosition.FD;
        } else if (button == downDefButton) {
            cardPosition = CardPosition.SET;
        }
        zone.setCardPosition(cardPosition);
        syncBattlePosition(cardPosition);
    }
}
