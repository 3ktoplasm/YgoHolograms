package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.entity.HoloDuelTileEntity;
import de.cas_ual_ty.ydm.duel.block.DuelBlockContainer;
import de.cas_ual_ty.ydm.duel.block.DuelTileEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;

public class HoloDuelBlockContainer extends DuelBlockContainer {
    public HoloDuelBlockContainer(MenuType<?> type, int id, Inventory playerInventory, FriendlyByteBuf extraData) {
        super(type, id, playerInventory, extraData);
    }

    public HoloDuelBlockContainer(MenuType<?> type, int id, Inventory playerInventory, BlockPos blockPos) {
        super(type, id, playerInventory, blockPos);
    }

    @Override
    public boolean stillValid(Player player) {
        return player.distanceToSqr((double)this.pos.getX() + (double)0.5F, (double)this.pos.getY() + (double)0.5F, (double)this.pos.getZ() + (double)0.5F) <= Math.pow(18 + 8, 2);
    }
}
