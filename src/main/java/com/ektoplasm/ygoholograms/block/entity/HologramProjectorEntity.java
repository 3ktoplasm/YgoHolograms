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
    private UUID summonUUID = null;
    private UUID cardUUID = null;
//    private Entity summon = null;
//    private Entity card = null;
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
        System.out.println("Saving " + pTag.get("inventory"));
        pTag.putBoolean("isSummoned", isSummoned);
        System.out.println("Saving isSummoned");
        if (isSummoned) {
            pTag.putUUID("summon", summonUUID);
            pTag.putUUID("card", cardUUID);
            System.out.println("Saving summonUUID");
            System.out.println("Saving cardUUID");
        }
        System.out.println("Saving battlePosition");
        pTag.putInt("battlePosition", battlePosition.ordinal());
        super.saveAdditional(pTag);
    }

    // Load saved data of existing entity already in the world when joining it
    @Override
    public void load(@NotNull CompoundTag pTag) {
        itemHandler.deserializeNBT(pTag.getCompound("inventory"));
        System.out.println("Loading " + pTag.get("inventory"));
        isSummoned = pTag.getBoolean("isSummoned");
        System.out.println("Loading isSummoned");
        if (isSummoned) {
            summonUUID = pTag.getUUID("summon");
            cardUUID = pTag.getUUID("card");
            System.out.println("Loading summonUUID");
            System.out.println("Loading cardUUID");
        }
        System.out.println("Loading battlePosition");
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
        Entity summon, card;
        if ((summon = level.getEntity(summonUUID)) != null) {
            summon.kill();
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

    public static void tick(Level level, BlockPos pos, BlockState state, HologramProjectorEntity blockEntity) {
        if (level.isClientSide()) {
            return;
        }
        float cardYRot = state.getValue(FACING).toYRot() - (blockEntity.getBattlePosition() == BattlePosition.ATTACK ? 0.0f : 90.0f);
//            Entity card;
//            if ((card = ((ServerLevel) level).getEntity(blockEntity.cardUUID)) != null) {
//                card.setYRot(state.getValue(FACING).toYRot());
//                card.setYHeadRot(card.getYRot());
//                card.setYBodyRot(card.getYRot());
//            }
//        }
//        if (blockEntity.getBattlePosition() == BattlePosition.DEFENSE) {
//            Entity card;
//            if ((card = ((ServerLevel) level).getEntity(blockEntity.cardUUID)) != null) {
//                card.setYRot(state.getValue(FACING).toYRot() - 90.0f);
//                card.setYHeadRot(card.getYRot());
//                card.setYBodyRot(card.getYRot());
//            }
//        }
        ItemStack itemstack = blockEntity.itemHandler.getStackInSlot(0);
        if (!blockEntity.isSummoned) {
            Item item = itemstack.getItem();
            if (item instanceof CardItem) {
                CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
                if (YGO_MONSTERS.containsKey(holder.card.id)) {
                    BlockPos spawnPos = pos.offset(state.getValue(FACING).getNormal().multiply(3));
//                    float spawnYRot = state.getValue(FACING).toYRot();
                    blockEntity.cardUUID = spawnAt(NORMAL_MONSTER_CARD.get(), (ServerLevel) level, spawnPos, cardYRot, 0.0f).getUUID();
                    blockEntity.summonUUID = spawnAt(((RegistryObject<EntityType<?>>) YGO_MONSTERS.get(holder.card.id)).get(),
                            (ServerLevel) level, spawnPos, state.getValue(FACING).toYRot(), 0.0f).getUUID();
                    blockEntity.isSummoned = true;
                    blockEntity.setChanged();
//                    blockEntity.summon = PETIT_ANGEL.get().spawn((ServerLevel) level, null, null, pos.offset(3, 0, 0),
//                            MobSpawnType.SPAWN_EGG, false, false);

//                    EntityType<?> entityType = ((RegistryObject<EntityType<?>>) YGO_MONSTERS.get(holder.card.id)).get();
//                    blockEntity.summon = entityType.create(level);
//                    blockEntity.summon.moveTo(pos.offset(state.getValue(FACING).getNormal().multiply(3)),
//                            state.getValue(FACING).toYRot(), 0.0F);
//                    Mob mob = (Mob) blockEntity.summon;
//                    mob.yHeadRot = mob.getYRot();
//                    mob.yBodyRot = mob.getYRot();
//                    ((ServerLevel) level).addFreshEntityWithPassengers(blockEntity.summon);

//                    if (!net.minecraftforge.event.ForgeEventFactory.doSpecialSpawn(mob, level,
//                            (float) mob.getX(), (float) mob.getY(), (float) mob.getZ(), null, MobSpawnType.SPAWN_EGG))
//                        mob.finalizeSpawn((ServerLevel) level, level.getCurrentDifficultyAt(mob.blockPosition()),
//                                MobSpawnType.SPAWN_EGG, (SpawnGroupData)null, null);
//                    blockEntity.summon = ((RegistryObject<EntityType <?>>) YGO_MONSTERS.get(holder.card.id)).get().
//                            spawn((ServerLevel) level, null, null, pos.offset(3, 0, 0),
//                            MobSpawnType.SPAWN_EGG, false, false);
//                    blockEntity.summon.setYBodyRot(0.0F);
//                    blockEntity.summon.setYHeadRot(0.0F);
//                    blockEntity.summon.setYRot(0.0F);
                }
            }
        } else {
//            Entity card;
//            if ((card = ((ServerLevel) level).getEntity(blockEntity.cardUUID)) != null) {
//                card.setYRot(cardYRot);
//            }
            if (itemstack.isEmpty()) {
                blockEntity.killSummon((ServerLevel) level);
                blockEntity.isSummoned = false;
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
                float cardYRot = this.getBlockState().getValue(FACING).toYRot() - (getBattlePosition() == BattlePosition.ATTACK ? 0.0f : 90.0f);
                card.setYRot(cardYRot);
                card.setYHeadRot(cardYRot);
                card.setYBodyRot(cardYRot);
            }
        }
    }
}
