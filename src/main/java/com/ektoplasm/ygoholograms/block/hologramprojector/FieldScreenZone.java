package com.ektoplasm.ygoholograms.block.hologramprojector;

import com.ektoplasm.ygoholograms.zones.FieldHologramZone;
import net.minecraft.client.gui.components.Button;
import net.minecraft.core.BlockPos;

public class FieldScreenZone extends ScreenZone {

    public FieldScreenZone(FieldHologramZone zone, int xSlot, int ySlot, BlockPos blockEntityPos) {
        super(zone, xSlot, ySlot, blockEntityPos);
    }

    @Override
    public void onButtonClicked(Button button) {

    }
}
