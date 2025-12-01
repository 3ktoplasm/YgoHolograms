package com.ektoplasm.ygoholograms.network;

import com.ektoplasm.ygoholograms.block.entity.HologramProjectorEntity;
import de.cas_ual_ty.ydm.duel.playfield.CardPosition;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class HologramProjectorMessages {

    public static class ChangeBattlePosition {
        public BlockPos hologramProjectorPos;
        public byte zoneId;
        public CardPosition cardPosition;

        public ChangeBattlePosition(BlockPos blockPos, byte zoneId, CardPosition cardPosition) {
            this.hologramProjectorPos = blockPos;
            this.zoneId = zoneId;
            this.cardPosition = cardPosition;
        }

        public static void encode(ChangeBattlePosition msg, FriendlyByteBuf buf) {
            buf.writeBlockPos(msg.hologramProjectorPos);
            buf.writeByte(msg.zoneId);
            buf.writeByte(msg.cardPosition.getIndex());
        }

        public static ChangeBattlePosition decode(FriendlyByteBuf buf) {
            BlockPos blockPos = buf.readBlockPos();
            byte zoneId = buf.readByte();
            byte index = buf.readByte();
            return new ChangeBattlePosition(blockPos, zoneId, CardPosition.getFromIndex(index));
        }

        public static void handle(ChangeBattlePosition msg, Supplier<NetworkEvent.Context> ctx) {
            NetworkEvent.Context context = ctx.get();
            context.enqueueWork(() -> {
                final BlockEntity blockentity = context.getSender().level.getBlockEntity(msg.hologramProjectorPos);
                if (blockentity instanceof HologramProjectorEntity HPEntity && HPEntity.getLevel() != null && !HPEntity.getLevel().isClientSide()) {
                    ServerLevel serverLevel = (ServerLevel) HPEntity.getLevel();
                    HPEntity.getZones().get(msg.zoneId).updateEntitiesAndSetCardPosition(serverLevel, msg.cardPosition, HPEntity.getCardHolderFromZoneId(msg.zoneId));
                    HPEntity.setChanged();
                }
            });
            context.setPacketHandled(true);
        }
    }
}
