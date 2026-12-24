package com.ektoplasm.ygoholograms.block.hologramprojector;

import com.ektoplasm.ygoholograms.YgoHolograms;
import com.ektoplasm.ygoholograms.zones.HologramZone;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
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

    protected void syncBattlePosition(CardPosition cardPosition) {
        YgoHolograms.channel.send(PacketDistributor.SERVER.noArg(),
                new HologramProjectorMessages.ChangeBattlePosition(blockEntityPos, zone.getZoneId(), cardPosition));
    }

    public abstract void onButtonClicked(Button button);

    public HologramZone getZone() {
        return zone;
    }
}
