package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.CardItem;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;

public abstract class CardZone {
    protected int zoneId;
    protected BlockPos pos;
    protected HologramProjectorEntity blockEntity;
    protected float yRot;

    protected int xSlot;
    protected int ySlot;

    protected boolean isSummoned = false;
    protected BattlePosition battlePosition;
    protected UUID cardUUID = null;

    public CardZone(int zoneId, BlockPos pos, HologramProjectorEntity blockEntity, int xSlot, int ySlot) {
        this.zoneId = zoneId;
        this.pos = pos;
        this.blockEntity = blockEntity;
        this.yRot = blockEntity.getBlockState().getValue(FACING).toYRot();
        this.xSlot = xSlot;
        this.ySlot = ySlot;
    }

    public BattlePosition getBattlePosition() {
        return battlePosition;
    }

    public abstract void setBattlePosition(BattlePosition battlePosition);

    public boolean isSummoned() {
        return isSummoned;
    }

    public void setSummoned(boolean summoned) {
        isSummoned = summoned;
        this.blockEntity.setChanged();
    }

    public int getZoneId() {
        return zoneId;
    }

    public int getXSlot() {
        return xSlot;
    }

    public int getYSlot() {
        return ySlot;
    }

    public UUID getCardUUID() {
        return cardUUID;
    }

    public void setCardUUID(UUID cardUUID) {
        this.cardUUID = cardUUID;
        this.blockEntity.setChanged();
    }

    public BlockPos getPos() {
        return pos;
    }

    public void setPos(BlockPos pos) {
        this.pos = pos;
    }

    public void saveAdditional(@NotNull CompoundTag pTag) {
        pTag.putBoolean(zoneId + "isSummoned", isSummoned);
        pTag.putInt(zoneId + "battlePosition", battlePosition.ordinal());
    }
    public void load(@NotNull CompoundTag pTag) {
        setSummoned(pTag.getBoolean(zoneId + "isSummoned"));
        setBattlePosition(BattlePosition.fromOrdinal(pTag.getInt(zoneId + "battlePosition")));
    }

    public void syncEntitiesWithItem(ServerLevel level) {
        ItemStack itemstack = blockEntity.getItemHandler().getStackInSlot(this.zoneId);
        if (!isSummoned) {
            Item item = itemstack.getItem();
            if (item instanceof CardItem) {
                CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
                spawnEntities(level, holder);
            }
        } else {
            if (itemstack.isEmpty()) {
                killEntities(level);
            }
        }
    }

    public void killEntities(ServerLevel level) {
        Entity card;
        if ((card = level.getEntity(cardUUID)) != null) {
            card.remove(Entity.RemovalReason.DISCARDED);
        }
        setSummoned(false);
    }

    public abstract void spawnEntities(ServerLevel level, CardHolder holder);
}
