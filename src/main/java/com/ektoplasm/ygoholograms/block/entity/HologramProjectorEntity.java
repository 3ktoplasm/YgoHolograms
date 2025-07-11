package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.screen.HologramProjectorMenu;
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
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;

public class HologramProjectorEntity extends BlockEntity implements MenuProvider {

    private final ItemStackHandler itemHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private boolean isSummoned = false;
    private boolean isMonsterSpawned = false;
    private UUID monsterUUID = null;
    private UUID cardUUID = null;
    private BattlePosition battlePosition = BattlePosition.ATTACK;

    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

    public HologramProjectorEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.HOLOGRAM_PROJECTOR.get(), pPos, pBlockState);
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Hologram Projector");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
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
        pTag.putBoolean("isSummoned", isSummoned);
        pTag.putBoolean("isMonsterSpawned", isMonsterSpawned);
        if (isSummoned && cardUUID != null) {
            pTag.putUUID("cardUUID", cardUUID);
            if (isMonsterSpawned && monsterUUID != null) {
                pTag.putUUID("monsterUUID", monsterUUID);
            }
        }
        pTag.putInt("battlePosition", battlePosition.ordinal());
        super.saveAdditional(pTag);
    }

    // Load saved data of existing entity already in the world when joining it
    @Override
    public void load(@NotNull CompoundTag pTag) {
        itemHandler.deserializeNBT(pTag.getCompound("inventory"));
        isSummoned = pTag.getBoolean("isSummoned");
        isMonsterSpawned = pTag.getBoolean("isMonsterSpawned");
        if (isSummoned) {
            cardUUID = pTag.getUUID("cardUUID");
            if (isMonsterSpawned) {
                monsterUUID = pTag.getUUID("monsterUUID");
            }
        }
        battlePosition = pTag.getInt("battlePosition") == 0 ? BattlePosition.ATTACK : BattlePosition.DEFENSE;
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

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    public void killSummon(ServerLevel level) {
        Entity monster, card;
        if ((monster = level.getEntity(monsterUUID)) != null) {
            monster.kill();
        }
        if ((card = level.getEntity(cardUUID)) != null) {
            card.kill();
        }
    }

    public static <T extends Entity> T spawnAt(EntityType<T> entityType, ServerLevel level,
                                               BlockPos pos, float yRot, float xRot) {
        T entity = entityType.create(level);
        entity.moveTo(pos, yRot, xRot);
        if (entity instanceof Mob) {
            Mob mob = (Mob) entity;
            mob.yHeadRot = mob.getYRot();
            mob.yBodyRot = mob.getYRot();
        }
        level.addFreshEntityWithPassengers(entity);
        return entity;
    }

    public float getCardYRot(BlockState state) {
        return state.getValue(FACING).toYRot() - (getBattlePosition() == BattlePosition.ATTACK ? 0.0f : 90.0f);
    }

    public float getCardYRot() {
        return this.getCardYRot(this.getBlockState());
    }

    public static void tick(Level level, BlockPos pos, BlockState state, HologramProjectorEntity blockEntity) {
        if (level.isClientSide()) {
            return;
        }
        ItemStack itemstack = blockEntity.itemHandler.getStackInSlot(0);
        if (!blockEntity.isSummoned) {
            Item item = itemstack.getItem();
            if (item instanceof CardItem) {
                CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
                BlockPos spawnPos = pos.offset(state.getValue(FACING).getNormal().multiply(3));
                blockEntity.cardUUID = spawnAt(NORMAL_MONSTER_CARD.get(), (ServerLevel) level, spawnPos, blockEntity.getCardYRot(state), 0.0f).getUUID();
                if (YGO_MONSTERS.containsKey(holder.card.id)) {
                    blockEntity.monsterUUID = spawnAt(((RegistryObject<EntityType<?>>) YGO_MONSTERS.get(holder.card.id)).get(),
                            (ServerLevel) level, spawnPos, state.getValue(FACING).toYRot(), 0.0f).getUUID();
                    blockEntity.isMonsterSpawned = true;
                }
                blockEntity.isSummoned = true;
                blockEntity.setChanged();
            }
        } else {
            if (itemstack.isEmpty()) {
                blockEntity.killSummon((ServerLevel) level);
                blockEntity.isSummoned = false;
                blockEntity.isMonsterSpawned = false;
                blockEntity.setChanged();
            }
        }
    }

    public BattlePosition getBattlePosition() {
        return battlePosition;
    }

    public void setBattlePosition(BattlePosition battlePosition) {
        this.battlePosition = battlePosition;
        if (!this.level.isClientSide()) {
            Entity card;
            if ((card = ((ServerLevel) this.level).getEntity(cardUUID)) != null) {
                float cardYRot = this.getCardYRot();
                card.setYRot(cardYRot);
                card.setYHeadRot(cardYRot);
                card.setYBodyRot(cardYRot);
            }
        }
    }
}
