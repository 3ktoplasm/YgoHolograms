package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.screen.HologramProjectorMenu;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.CardItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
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
import java.util.Random;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;

public class HologramProjectorEntity extends BlockEntity implements MenuProvider {

    private ArrayList<HologramZone> zones;
    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();
    public int lifePoints = 8000;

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
        Direction facingDirection = pBlockState.getValue(FACING);
        Vec3i frontalDisplacement = facingDirection.getNormal().multiply(6); // Holograms spawn 6 blocks ahead of the hologram projector
        Vec3i verticalDisplacement = Direction.DOWN.getNormal().multiply(3);
        Vec3i lateralDisplacement;
        zones = new ArrayList<>(11);
        // Add Monster zones
        for (byte i = 0; i < 5; i++) {
            lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * (i-2)); // Shift hologram laterally according to the zone index
            zones.add(i, new MonsterHologramZone(i, pPos.offset(verticalDisplacement).offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
        }
        // Add Spell&Trap zones
        frontalDisplacement = facingDirection.getNormal().multiply(3);
        for (byte i = 5; i < 10; i++) {
            lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * (i-7)); // Shift hologram laterally according to the zone index
            zones.add(i, new SpellTrapHologramZone(i, pPos.offset(verticalDisplacement).offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
        }
        // Add Field zone
        frontalDisplacement = facingDirection.getNormal().multiply(6);
        lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * (-3));
        zones.add(10, new FieldHologramZone((byte) 10, pPos.offset(verticalDisplacement).offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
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
        pTag.putInt("LifePoints", lifePoints);
        super.saveAdditional(pTag);
    }

    // Load saved data of existing entity already in the world when joining it
    @Override
    public void load(@NotNull CompoundTag pTag) {
        itemHandler.deserializeNBT(pTag.getCompound("inventory"));
        zones.forEach(zone -> zone.load(pTag));
        lifePoints = pTag.getInt("LifePoints");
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
                    Random r = new Random();
                    blockEntity.lifePoints = r.nextInt(8001);
                    level.sendBlockUpdated(pos, state, state, 3);
                    blockEntity.setChanged();
                }
            });
        }
    }
}
