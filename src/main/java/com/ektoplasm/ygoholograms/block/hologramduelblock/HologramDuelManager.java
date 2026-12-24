package com.ektoplasm.ygoholograms.block.hologramduelblock;

import de.cas_ual_ty.ydm.duel.DuelManager;
import de.cas_ual_ty.ydm.duel.DuelState;
import de.cas_ual_ty.ydm.duel.network.DuelMessageHeader;

import java.util.function.Supplier;

public class HologramDuelManager extends DuelManager {
    public HologramDuelManager(boolean isRemote, Supplier<DuelMessageHeader> header) {
        super(isRemote, header);
    }

    // This prevents the game from resetting when players close the container.
    // Players should have the right to admire the holograms plenty, shouldn't they?
    @Override
    protected void onEveryoneLeft() {}

    // This restores the resetting mechanism for draws and admitted defeats that was lost by the @Override above.
    @Override
    public void setDuelStateAndUpdate(DuelState duelState)
    {
        if(duelState == DuelState.END)
        {
            doForAllPlayers(this::kickPlayer);
            reset(); // Unique addition to the original method
            return;
        }

        this.duelState = duelState;

        if(!isRemote)
        {
            updateDuelStateToAll();
        }
    }
}
