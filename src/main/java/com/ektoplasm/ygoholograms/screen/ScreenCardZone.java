package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.CardZone;
import net.minecraft.client.gui.components.Button;

public abstract class ScreenCardZone {
    protected CardZone zone;
    public int xSlot;
    public int ySlot;

    public ScreenCardZone(CardZone zone, int xSlot, int ySlot) {
        this.zone = zone;
        this.xSlot = xSlot;
        this.ySlot = ySlot;
    }

    public abstract void onButtonClicked(Button button);

    public CardZone getZone() {
        return zone;
    }
}
