package com.ektoplasm.ygoholograms.block.hologramprojector;


import com.ektoplasm.ygoholograms.ModBlockEntities;
import com.ektoplasm.ygoholograms.zones.*;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.CardItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;

import static com.ektoplasm.ygoholograms.block.hologramprojector.HologramProjector.FACING;

public class HologramProjectorEntity extends BlockEntity implements MenuProvider {

    private ArrayList<HologramZone> zones;
    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

    private final ItemStackHandler itemHandler = new ItemStackHandler(11) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    public ItemStackHandler getItemHandler() {
        return itemHandler;
    }

    public ArrayList<HologramZone> getZones() {
        return zones;
    }

    public HologramProjectorEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.HOLOGRAM_PROJECTOR.get(), pPos, pBlockState);
        Direction facingDirection = getBlockState().getValue(FACING);
        zones = new ArrayList<>(11);
        // Add Monster zones
        for (byte i = 0; i < 5; i++) {
            zones.add(i, new MonsterHologramZone(i, 4-i, getBlockPos(), facingDirection));
        }
        // Add Spell&Trap zones
        for (byte i = 5; i < 10; i++) {
            zones.add(i, new SpellTrapHologramZone(i, 4-(i-5), getBlockPos(), facingDirection));
        }
        zones.add(10, new FieldHologramZone((byte) 10, 5, getBlockPos(), facingDirection));
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.literal("Hologram Projector");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, @NotNull Inventory pPlayerInventory, @NotNull Player pPlayer) {
        return new HologramProjectorMenu(pContainerId, pPlayerInventory, this);
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return lazyItemHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void onLoad() {
        super.onLoad();
        lazyItemHandler = LazyOptional.of(() -> itemHandler);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        lazyItemHandler.invalidate();
    }

    // Save data for when you leave the world
    @Override
    protected void saveAdditional(CompoundTag pTag) {
        pTag.put("inventory", itemHandler.serializeNBT());
        zones.forEach(zone -> zone.saveAdditional(pTag));
        super.saveAdditional(pTag);
    }

    // Load saved data of existing entity already in the world when joining it
    @Override
    public void load(@NotNull CompoundTag pTag) {
        itemHandler.deserializeNBT(pTag.getCompound("inventory"));
        zones.forEach(zone -> zone.load(pTag));
        super.load(pTag);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        load(tag);
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    public CardHolder getCardHolderFromZoneId(byte zoneId) {
        ItemStack itemStack = getItemHandler().getStackInSlot(zoneId);
        if (!itemStack.isEmpty() && itemStack.getItem() instanceof CardItem item) {
            return item.getCardHolder(itemStack);
        }
        return null;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, HologramProjectorEntity blockEntity) {
        if (!level.isClientSide()) {
            blockEntity.zones.forEach(zone -> {
                CardHolder holder = blockEntity.getCardHolderFromZoneId(zone.getZoneId());
                if (zone.updateEntities((ServerLevel) level, holder)) {
                    blockEntity.setChanged();
                }
            });
        }
    }
}
