package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.HologramZone;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
import net.minecraft.client.gui.components.Button;
import net.minecraft.core.BlockPos;
import net.minecraftforge.network.PacketDistributor;

public abstract class ScreenZone {
    protected HologramZone zone;
    public int xSlot;
    public int ySlot;
    private final BlockPos blockEntityPos;

    public ScreenZone(HologramZone zone, int xSlot, int ySlot, BlockPos blockEntityPos) {
        this.zone = zone;
        this.xSlot = xSlot;
        this.ySlot = ySlot;
        this.blockEntityPos = blockEntityPos;
    }

    protected void syncBattlePosition(BattlePosition battlePosition) {
        YGOHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                new HologramProjectorMessages.ChangeBattlePosition(blockEntityPos, zone.getZoneId(), battlePosition));
    }

    public abstract void onButtonClicked(Button button);

    public HologramZone getZone() {
        return zone;
    }
}
