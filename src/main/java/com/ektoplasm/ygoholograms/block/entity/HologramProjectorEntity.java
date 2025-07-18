package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import com.ektoplasm.ygoholograms.screen.HologramProjectorMenu;
import com.ektoplasm.ygoholograms.screen.MonsterZone;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.CardItem;
import de.cas_ual_ty.ydm.card.properties.MonsterProperties;
import de.cas_ual_ty.ydm.card.properties.MonsterType;
import de.cas_ual_ty.ydm.card.properties.Type;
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
import org.apache.logging.log4j.core.jmx.Server;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.UUID;

import static com.ektoplasm.ygoholograms.block.custom.HologramProjector.FACING;
import static com.ektoplasm.ygoholograms.entity.ModEntityTypes.*;

public class HologramProjectorEntity extends BlockEntity implements MenuProvider {

    private final ItemStackHandler itemHandler = new ItemStackHandler(5) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    public ItemStackHandler getItemHandler() {
        return itemHandler;
    }

//    public boolean isSummoned() {
//        return isSummoned;
//    }
//
//    public void setSummoned(boolean summoned) {
//        isSummoned = summoned;
//        if (!summoned) setMonsterSpawned(false);
//        setChanged();
//    }
//
//    public boolean isMonsterSpawned() {
//        return isMonsterSpawned;
//    }
//
//    public void setMonsterSpawned(boolean monsterSpawned) {
//        isMonsterSpawned = monsterSpawned;
//        if (monsterSpawned) setSummoned(true);
//        setChanged();
//    }
//
//    public UUID getMonsterUUID() {
//        return monsterUUID;
//    }
//
//    public void setMonsterUUID(UUID monsterUUID) {
//        this.monsterUUID = monsterUUID;
//        setChanged();
//    }
//
//    public UUID getCardUUID() {
//        return cardUUID;
//    }
//
//    public void setCardUUID(UUID cardUUID) {
//        this.cardUUID = cardUUID;
//        setChanged();
//    }
//
//    public BattlePosition getBattlePosition() {
//        return battlePosition;
//    }
//
//    public void setBattlePosition(BattlePosition battlePosition) {
//        if (this.level != null && !this.level.isClientSide()) {
//            ServerLevel serverLevel = (ServerLevel) this.level;
//            Entity card;
//            if ((card = serverLevel.getEntity(getCardUUID())) != null) {
//                if (this.battlePosition.isFaceUp() && battlePosition.isFaceDown()) {
//                    if (isMonsterSpawned()) {
//                        Entity monster;
//                        if ((monster = serverLevel.getEntity(getMonsterUUID())) != null) {
//                            monster.remove(Entity.RemovalReason.DISCARDED);
//                        }
//                        setMonsterSpawned(false);
//                    }
//                    card.remove(Entity.RemovalReason.DISCARDED);
//                    setSummoned(false);
//                } else if (this.battlePosition.isFaceDown() && battlePosition.isFaceUp()) {
//                    card.remove(Entity.RemovalReason.DISCARDED);
//                    setSummoned(false);
//                }
//                ItemStack itemstack = itemHandler.getStackInSlot(0);
//                if (!isSummoned()) {
//                    Item item = itemstack.getItem();
//                    if (item instanceof CardItem) {
//                        CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
//                        spawnCardAndMonster(serverLevel, getBlockPos(), getBlockState(), holder, battlePosition, this);
//                    }
//                } else {
//                    float cardYRot = getCardYRot(battlePosition, getBlockState());
//                    card.setYRot(cardYRot);
//                    card.setYHeadRot(cardYRot);
//                    card.setYBodyRot(cardYRot);
//                    card.setXRot(getCardXRot());
//                }
//            }
//        }
//        this.battlePosition = battlePosition;
//        this.setChanged();
//    }
//
//    private boolean isSummoned = false;
//    private boolean isMonsterSpawned = false;
//    private UUID monsterUUID = null;
//    private UUID cardUUID = null;
//    private BattlePosition battlePosition = BattlePosition.UP_ATTACK;

    private ArrayList<MonsterZone> monsterZones;

    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();

    public ArrayList<MonsterZone> getMonsterZones() {
        return monsterZones;
    }

    public HologramProjectorEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.HOLOGRAM_PROJECTOR.get(), pPos, pBlockState);
        Direction facingDirection = pBlockState.getValue(FACING);
        Vec3i frontalDisplacement = facingDirection.getNormal().multiply(6); // Holograms spawn 6 blocks ahead of the hologram projector
        Vec3i lateralDisplacement;
        monsterZones = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * (i-2)); // Shift hologram laterally according to the zone index
            monsterZones.add(i, new MonsterZone(i, pPos.offset(frontalDisplacement).offset(lateralDisplacement),
                    this, 80 + 18 * (i-2), 42));
        }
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
        monsterZones.forEach(monsterZone -> monsterZone.saveAdditional(pTag));
        super.saveAdditional(pTag);
    }

    // Load saved data of existing entity already in the world when joining it
    @Override
    public void load(@NotNull CompoundTag pTag) {
        itemHandler.deserializeNBT(pTag.getCompound("inventory"));
        monsterZones.forEach(monsterZone -> monsterZone.load(pTag));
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

//    public void killSummon(ServerLevel level) {
//        Entity monster, card;
//        if ((monster = level.getEntity(monsterUUID)) != null) {
//            monster.kill();
//        }
//        if ((card = level.getEntity(cardUUID)) != null) {
//            card.kill();
//        }
//        setSummoned(false);
//    }

//    public static BlockPos getSpawnPos(BlockPos blockPos, BlockState state) {
//        return blockPos.offset(state.getValue(FACING).getNormal().multiply(3));
//    }
//
//    public static void spawnCardAndMonster(ServerLevel level, BlockPos pos, BlockState state, CardHolder holder,
//                                    BattlePosition battlePosition, HologramProjectorEntity blockEntity) {
//        BlockPos spawnPos = getSpawnPos(pos, state);
//        if (battlePosition.isFaceUp()) {
//            EntityType<CardHologramEntity> cardEntityType = NORMAL_MONSTER_CARD.get();
//            if (holder.getCard().getIsMonster() && holder.getCard() instanceof MonsterProperties properties) {
//                if (properties.getMonsterType() == null && properties.hasEffect) {
//                    cardEntityType = EFFECT_MONSTER_CARD.get();
//                } else if (properties.getMonsterType() == MonsterType.FUSION) {
//                    cardEntityType = FUSION_MONSTER_CARD.get();
//                } else if (properties.getMonsterType() == MonsterType.RITUAL) {
//                    cardEntityType = RITUAL_MONSTER_CARD.get();
//                }
//            }
//            blockEntity.setCardUUID(spawnAt(cardEntityType, level, spawnPos,
//                    getCardYRot(battlePosition, state), getCardXRot(state)).getUUID());
//            if (YGO_MONSTERS.containsKey(holder.getCard().getId())) {
//                blockEntity.setMonsterUUID(spawnAt((YGO_MONSTERS.get(holder.getCard().getId())).get(),
//                        level, spawnPos, state.getValue(FACING).toYRot(), 0.0f).getUUID());
//                blockEntity.setMonsterSpawned(true);
//            }
//        } else {
//            blockEntity.setCardUUID(spawnAt(CARD_BACK.get(), level, spawnPos,
//                    getCardYRot(battlePosition, state), getCardXRot(state)).getUUID());
//        }
//        blockEntity.setSummoned(true);
//    }
//
//    public static <T extends Entity> T spawnAt(EntityType<T> entityType, ServerLevel level,
//                                               BlockPos pos, float yRot, float xRot) {
//        T entity = entityType.create(level);
//        if (entity != null) {
//            entity.moveTo(pos, yRot, xRot);
//            if (entity instanceof Mob mob) {
//                mob.yHeadRot = mob.getYRot();
//                mob.yBodyRot = mob.getYRot();
//            }
//            level.addFreshEntityWithPassengers(entity);
//        }
//        return entity;
//    }
//
//    public static float getCardYRot(BattlePosition battlePosition, BlockState state) {
//        return state.getValue(FACING).toYRot() - (battlePosition.isAttack() ? 0.0f : 90.0f);
//    }
//
//    public float getCardYRot(BattlePosition battlePosition) {
//        return getCardYRot(battlePosition, this.getBlockState());
//    }
//
//    public static float getCardXRot(BlockState state) {
//        return 0.0f;
////        return getBattlePosition() == BattlePosition.UP_ATTACK ? 0.0f : 180.0f;
//    }
//
//    public float getCardXRot() {
//        return getCardXRot(this.getBlockState());
//    }

    public static void tick(Level level, BlockPos pos, BlockState state, HologramProjectorEntity blockEntity) {
        if (level.isClientSide()) {
//            System.out.println("Client side battle position = " + blockEntity.getBattlePosition());
            return;
        }
//        System.out.println("Server side battle position = " + blockEntity.getBattlePosition());
//        ItemStack itemstack = blockEntity.itemHandler.getStackInSlot(0);
//        if (!blockEntity.isSummoned()) {
//            Item item = itemstack.getItem();
//            if (item instanceof CardItem) {
//                CardHolder holder = ((CardItem) item).getCardHolder(itemstack);
//                spawnCardAndMonster((ServerLevel) level, pos, state, holder, blockEntity.getBattlePosition(), blockEntity);
//            }
//        } else {
//            if (itemstack.isEmpty()) {
//                blockEntity.killSummon((ServerLevel) level);
//            }
//        }
        blockEntity.monsterZones.forEach(monsterZone -> monsterZone.syncEntitiesWithItem((ServerLevel) level));
    }
}
