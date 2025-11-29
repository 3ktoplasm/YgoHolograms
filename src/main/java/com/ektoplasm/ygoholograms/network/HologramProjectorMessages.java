package com.ektoplasm.ygoholograms.network;

import com.ektoplasm.ygoholograms.block.entity.BattlePosition;
import com.ektoplasm.ygoholograms.block.entity.HologramProjectorEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class HologramProjectorMessages {

    public static class ChangeBattlePosition {
        public BlockPos hologramProjectorPos;
        public int zoneId;
        public BattlePosition battlePosition;

        public ChangeBattlePosition(BlockPos blockPos, int zoneId, BattlePosition battlePosition) {
            this.hologramProjectorPos = blockPos;
            this.zoneId = zoneId;
            this.battlePosition = battlePosition;
        }

        public static void encode(ChangeBattlePosition msg, FriendlyByteBuf buf) {
            buf.writeBlockPos(msg.hologramProjectorPos);
            buf.writeInt(msg.zoneId);
            buf.writeInt(msg.battlePosition.ordinal());
        }

        public static ChangeBattlePosition decode(FriendlyByteBuf buf) {
            BlockPos blockPos = buf.readBlockPos();
            int zoneId = buf.readInt();
            int code = buf.readInt();
            return new ChangeBattlePosition(blockPos, zoneId, BattlePosition.fromOrdinal(code));
        }

        public static void handle(ChangeBattlePosition msg, Supplier<NetworkEvent.Context> ctx) {
            NetworkEvent.Context context = ctx.get();
            context.enqueueWork(() -> {
                final BlockEntity blockentity = context.getSender().level.getBlockEntity(msg.hologramProjectorPos);
                if (blockentity instanceof HologramProjectorEntity HPEntity && HPEntity.getLevel() != null && !HPEntity.getLevel().isClientSide()) {
                    ServerLevel serverLevel = (ServerLevel) HPEntity.getLevel();
                    HPEntity.getZones().get(msg.zoneId).updateEntitiesAndSetBattlePosition(serverLevel, msg.battlePosition, HPEntity.getItemHandler().getStackInSlot(msg.zoneId));
                    HPEntity.setChanged();
                }
            });
            context.setPacketHandled(true);
        }
    }
}
