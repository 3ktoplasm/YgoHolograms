package com.ektoplasm.ygoholograms.network;

import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.HologramProjectorEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class HologramProjectorMessages {

    public static class ChangeBattlePosition {
        public BlockPos hologramProjectorPos;
        public BattlePosition battlePosition;

        public ChangeBattlePosition(BlockPos blockPos, BattlePosition battlePosition) {
            this.hologramProjectorPos = blockPos;
            this.battlePosition = battlePosition;
        }

        public static void encode(ChangeBattlePosition msg, FriendlyByteBuf buf) {
            buf.writeBlockPos(msg.hologramProjectorPos);
            buf.writeInt(msg.battlePosition.ordinal());
        }

        public static ChangeBattlePosition decode(FriendlyByteBuf buf) {
            BlockPos blockPos = buf.readBlockPos();
            int code = buf.readInt();
            return new ChangeBattlePosition(blockPos, code == 0 ? BattlePosition.ATTACK : BattlePosition.DEFENSE);
        }

        public static void handle(ChangeBattlePosition msg, Supplier<NetworkEvent.Context> ctx) {
            NetworkEvent.Context context = ctx.get();
            context.enqueueWork(() -> {
                final BlockEntity blockentity = context.getSender().level.getBlockEntity(msg.hologramProjectorPos);
                if (blockentity instanceof HologramProjectorEntity) {
                    HologramProjectorEntity HPEntity = (HologramProjectorEntity) blockentity;
                    HPEntity.setBattlePosition(msg.battlePosition);
                }
            });
            context.setPacketHandled(true);
        }
    }
}
