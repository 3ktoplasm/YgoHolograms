package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.screen.HoloDuelBlockContainer;
import com.ektoplasm.ygoholograms.screen.ModMenuTypes;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.DuelManager;
import de.cas_ual_ty.ydm.duel.block.DuelTileEntity;
import de.cas_ual_ty.ydm.duel.playfield.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class HoloDuelTileEntity extends DuelTileEntity {
    private List<HologramZone> holoZones;
    private List<HologramZone> P1HoloZones;
    private List<HologramZone> P2HoloZones;

    private MonsterHologramZone extraMonsterHoloZoneLeft;
    private MonsterHologramZone extraMonsterHoloZoneRight;
    private byte extraMonsterLeftZoneId;
    private byte extraMonsterRightZoneId;
    private ZoneOwner extraMonsterLeftOwner = ZoneOwner.NONE;
    private ZoneOwner extraMonsterRightOwner = ZoneOwner.NONE;

    private ZoneOwner sidePlayer = ZoneOwner.PLAYER1;
    private List<Byte> zonePfIds;

    private int myLP;
    private int oppLP;

    private boolean isActive = false;

    public HoloDuelTileEntity(BlockEntityType<? extends HoloDuelTileEntity> tileEntityType, BlockPos pos, BlockState state)
    {
        super(tileEntityType, pos, state);
        duelManager = null;
        this.isActive = isActive(pos, state);
    }

    public static BlockPos getLinkPos(BlockPos pos, Direction direction) {
        return pos.offset(direction.getNormal().multiply(18));
    }

    public BlockPos getLinkPos() {
        return getLinkPos(getBlockPos(), getBlockState().getValue(HorizontalDirectionalBlock.FACING).getOpposite());
    }

    public static boolean isActive(BlockPos pos, BlockPos linkPos) {
        return !(pos.getX() >= linkPos.getX() && pos.getZ() >= linkPos.getZ());
    }

    public static boolean isActive(BlockPos pos, Direction direction) {
        BlockPos linkPos = getLinkPos(pos, direction);
        return isActive(pos, linkPos);
    }

    public static boolean isActive(BlockPos pos, BlockState state) {
        return isActive(pos, state.getValue(HorizontalDirectionalBlock.FACING).getOpposite());
    }

    public boolean isActive() {
        return isActive;
    }

    public ZoneOwner getSidePlayer() {
        return sidePlayer;
    }

    public void setSidePlayer(ZoneOwner sidePlayer) {
        this.sidePlayer = sidePlayer;
    }

    @Override
    public DuelManager createDuelManager() {
        return new HoloDuelManager(this.level.isClientSide, this::createHeader);
    }

    private static BlockPos getHZPos(byte index, BlockPos pos, Direction direction, int row, boolean mySide) {
        int delta = 3 * (mySide? -1: 1);
        Vec3i frontalDisplacement = direction.getNormal().multiply(9 + row * delta);
        Vec3i lateralDisplacement = direction.getCounterClockWise().getNormal().multiply(- delta * (index - 2));
        Vec3i verticalDisplacement = Direction.DOWN.getNormal().multiply(3);
        return pos.offset(frontalDisplacement).offset(lateralDisplacement).offset(verticalDisplacement);
    }

    @Override
    public void setLevel(Level world)
    {
        super.setLevel(world);

        if (!isActive()) return;

        // world is still null at constructor, so we gotta do this here
        duelManager = createDuelManager();

        // Create hologram zones
        int NUMBER_OF_ZONES = 12;
        holoZones = new ArrayList<>(NUMBER_OF_ZONES * 2);
        P1HoloZones = new ArrayList<>(NUMBER_OF_ZONES);
        P2HoloZones = new ArrayList<>(NUMBER_OF_ZONES);
        zonePfIds = new ArrayList<>(NUMBER_OF_ZONES * 2);
        Direction facingDirection = getBlockState().getValue(HorizontalDirectionalBlock.FACING).getOpposite();
        byte zoneId = 0;
        byte stI1 = 0;
        byte mI1 = 0;
        byte stI2 = 0;
        byte mI2 = 0;
        for (Zone zone : duelManager.getPlayField().getZones()) {
            if (zone.getOwner() == ZoneOwner.PLAYER1) {
                if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                    SpellTrapHologramZone holoZone = new SpellTrapHologramZone(zoneId++, getHZPos(stI1++, getBlockPos(), facingDirection, 2, true), facingDirection.toYRot());
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    zonePfIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    MonsterHologramZone holoZone = new MonsterHologramZone(zoneId++, getHZPos(mI1++, getBlockPos(), facingDirection, 1, true), facingDirection.toYRot());
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    zonePfIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    FieldHologramZone holoZone = new FieldHologramZone(zoneId++, getHZPos((byte)5, getBlockPos(), facingDirection, 1, true), facingDirection.toYRot());
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    zonePfIds.add(zone.index);
                }
            } else if (zone.getOwner() == ZoneOwner.PLAYER2) {
                if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                    SpellTrapHologramZone holoZone = new SpellTrapHologramZone(zoneId++, getHZPos(stI2++, getBlockPos(), facingDirection, 2, false), facingDirection.getOpposite().toYRot());
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    zonePfIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    MonsterHologramZone holoZone = new MonsterHologramZone(zoneId++, getHZPos(mI2++, getBlockPos(), facingDirection, 1, false), facingDirection.getOpposite().toYRot());
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    zonePfIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    FieldHologramZone holoZone = new FieldHologramZone(zoneId++, getHZPos((byte)5, getBlockPos(), facingDirection, 1, false), facingDirection.getOpposite().toYRot());
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    zonePfIds.add(zone.index);
                }
            } else {
                if (zone.getType() == ZoneTypes.EXTRA_MONSTER_LEFT.get()) {
                    extraMonsterLeftZoneId = zoneId++;
                    extraMonsterHoloZoneLeft = new MonsterHologramZone(extraMonsterLeftZoneId, getHZPos((byte)3, getBlockPos(), facingDirection, 0, true), facingDirection.toYRot());
                    holoZones.add(extraMonsterHoloZoneLeft);
                    zonePfIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.EXTRA_MONSTER_RIGHT.get()) {
                    extraMonsterRightZoneId = zoneId++;
                    extraMonsterHoloZoneRight = new MonsterHologramZone(extraMonsterRightZoneId, getHZPos((byte)1, getBlockPos(), facingDirection, 0, true), facingDirection.toYRot());
                    holoZones.add(extraMonsterHoloZoneRight);
                    zonePfIds.add(zone.index);
                }
            }
        }
    }

    public List<HologramZone> getHoloZones() {
        return holoZones;
    }

    public List<Byte> getZonePfIds() {
        return zonePfIds;
    }

    @Override
    public @NotNull Component getDisplayName()
    {
        return Component.literal("Holo Duel");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new HoloDuelBlockContainer(ModMenuTypes.HOLO_DUEL_BLOCK_CONTAINER.get(), id, playerInv, this.worldPosition);
    }

    // Save data for when you leave the world
    @Override
    protected void saveAdditional(CompoundTag pTag) {
        pTag.putInt("myLP", myLP);
        super.saveAdditional(pTag);
    }

    // Load saved data of existing entity already in the world when joining it
    @Override
    public void load(@NotNull CompoundTag pTag) {
        myLP = pTag.getInt("myLP");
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

    public static void tick(Level level, BlockPos pos, BlockState state, HoloDuelTileEntity blockEntity) {
        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) level;

            if (blockEntity.isActive()) {
                // Update like points to display
                if (blockEntity.getSidePlayer() == ZoneOwner.PLAYER1) {
                    blockEntity.myLP = blockEntity.duelManager.getPlayField().player1LP;
                    blockEntity.oppLP = blockEntity.duelManager.getPlayField().player2LP;
                } else {
                    blockEntity.myLP = blockEntity.duelManager.getPlayField().player2LP;
                    blockEntity.oppLP = blockEntity.duelManager.getPlayField().player1LP;
                }
                serverLevel.sendBlockUpdated(pos, state, state, 3);

                Direction facingDirection = state.getValue(HorizontalDirectionalBlock.FACING).getOpposite();

                if (blockEntity.duelManager != null) {
                    // Switch holograms' side if it changed depending on where the players are in the 3d world
                    if (blockEntity.duelManager.player1 != null && blockEntity.duelManager.player2 != null) {
                        double P1Dist = pos.distSqr(blockEntity.duelManager.player1.getOnPos().above());
                        double P2Dist = pos.distSqr(blockEntity.duelManager.player2.getOnPos().above());
                        if ((P1Dist < P2Dist && blockEntity.getSidePlayer() != ZoneOwner.PLAYER1) || (P1Dist > P2Dist && blockEntity.getSidePlayer() != ZoneOwner.PLAYER2)) {
                            boolean P1Side = P1Dist < P2Dist;
                            blockEntity.setSidePlayer(P1Side ? ZoneOwner.PLAYER1 : ZoneOwner.PLAYER2);
                            byte stI1 = 0;
                            byte mI1 = 0;
                            float yRot1 = P1Side ? facingDirection.toYRot() : facingDirection.getOpposite().toYRot();
                            for (HologramZone holoZone : blockEntity.P1HoloZones) {
                                holoZone.killEntities(serverLevel);
                                if (holoZone instanceof FieldHologramZone) {
                                    holoZone.setPos(getHZPos((byte) 5, blockEntity.getBlockPos(), facingDirection, 1, P1Side));
                                } else if (holoZone instanceof SpellTrapHologramZone) {
                                    holoZone.setPos(getHZPos(stI1++, blockEntity.getBlockPos(), facingDirection, 2, P1Side));
                                } else if (holoZone instanceof MonsterHologramZone) {
                                    holoZone.setPos(getHZPos(mI1++, blockEntity.getBlockPos(), facingDirection, 1, P1Side));
                                }
                                holoZone.setyRot(yRot1);
                            }
                            byte stI2 = 0;
                            byte mI2 = 0;
                            float yRot2 = P1Side ? facingDirection.getOpposite().toYRot() : facingDirection.toYRot();
                            for (HologramZone holoZone : blockEntity.P2HoloZones) {
                                holoZone.killEntities(serverLevel);
                                if (holoZone instanceof FieldHologramZone) {
                                    holoZone.setPos(getHZPos((byte) 5, blockEntity.getBlockPos(), facingDirection, 1, !P1Side));
                                } else if (holoZone instanceof SpellTrapHologramZone) {
                                    holoZone.setPos(getHZPos(stI2++, blockEntity.getBlockPos(), facingDirection, 2, !P1Side));
                                } else if (holoZone instanceof MonsterHologramZone) {
                                    holoZone.setPos(getHZPos(mI2++, blockEntity.getBlockPos(), facingDirection, 1, !P1Side));
                                }
                                holoZone.setyRot(yRot2);
                            }
                            blockEntity.extraMonsterHoloZoneLeft.killEntities(serverLevel);
                            blockEntity.extraMonsterHoloZoneLeft.setPos(getHZPos((byte) 3, blockEntity.getBlockPos(), facingDirection, 0, P1Side));
                            byte zoneLeftPfId = blockEntity.getZonePfIds().get(blockEntity.extraMonsterLeftZoneId);
                            ZoneOwner zoneLeftOwner = blockEntity.duelManager.getPlayField().getZones().get(zoneLeftPfId).getOwner();
                            if (zoneLeftOwner == blockEntity.getSidePlayer()) {
                                blockEntity.extraMonsterHoloZoneLeft.setyRot(facingDirection.toYRot());
                            } else {
                                blockEntity.extraMonsterHoloZoneLeft.setyRot(facingDirection.getOpposite().toYRot());
                            }
                            blockEntity.extraMonsterHoloZoneRight.killEntities(serverLevel);
                            blockEntity.extraMonsterHoloZoneRight.setPos(getHZPos((byte) 1, blockEntity.getBlockPos(), facingDirection, 0, P1Side));
                            byte zoneRightPfId = blockEntity.getZonePfIds().get(blockEntity.extraMonsterRightZoneId);
                            ZoneOwner zoneRightOwner = blockEntity.duelManager.getPlayField().getZones().get(zoneRightPfId).getOwner();
                            if (zoneRightOwner == blockEntity.getSidePlayer()) {
                                blockEntity.extraMonsterHoloZoneRight.setyRot(facingDirection.toYRot());
                            } else {
                                blockEntity.extraMonsterHoloZoneRight.setyRot(facingDirection.getOpposite().toYRot());
                            }
                        }
                    }

                    // If there is a card placed on an extra monster zone, make sure to orient the hologram
                    // in the correct direction to reflect the owner of the card
                    byte zoneLeftPfId = blockEntity.getZonePfIds().get(blockEntity.extraMonsterLeftZoneId);
                    ZoneOwner zoneLeftOwner = blockEntity.duelManager.getPlayField().getZones().get(zoneLeftPfId).getOwner();
                    if (zoneLeftOwner != ZoneOwner.NONE && (blockEntity.extraMonsterLeftOwner == ZoneOwner.NONE
                            || blockEntity.extraMonsterLeftOwner != zoneLeftOwner)) {
                        blockEntity.extraMonsterHoloZoneLeft.killEntities(serverLevel);
                        blockEntity.extraMonsterLeftOwner = zoneLeftOwner;
                        if (zoneLeftOwner == blockEntity.getSidePlayer()) {
                            blockEntity.extraMonsterHoloZoneLeft.setyRot(facingDirection.toYRot());
                        } else {
                            blockEntity.extraMonsterHoloZoneLeft.setyRot(facingDirection.getOpposite().toYRot());
                        }
                    }
                    byte zoneRightPfId = blockEntity.getZonePfIds().get(blockEntity.extraMonsterRightZoneId);
                    ZoneOwner zoneRightOwner = blockEntity.duelManager.getPlayField().getZones().get(zoneRightPfId).getOwner();
                    if (zoneRightOwner != ZoneOwner.NONE && (blockEntity.extraMonsterRightOwner == ZoneOwner.NONE
                            || blockEntity.extraMonsterRightOwner != zoneRightOwner)) {
                        blockEntity.extraMonsterHoloZoneRight.killEntities(serverLevel);
                        blockEntity.extraMonsterRightOwner = zoneRightOwner;
                        if (zoneRightOwner == blockEntity.getSidePlayer()) {
                            blockEntity.extraMonsterHoloZoneRight.setyRot(facingDirection.toYRot());
                        } else {
                            blockEntity.extraMonsterHoloZoneRight.setyRot(facingDirection.getOpposite().toYRot());
                        }
                    }

                    // Update hologram entities
                    blockEntity.getHoloZones().forEach(holoZone -> {
                        byte zonePfId = blockEntity.getZonePfIds().get(holoZone.getZoneId());
                        Zone zone = blockEntity.duelManager.getPlayField().getZones().get(zonePfId);
                        DuelCard duelCard = zone.getTopCardSafely();
                        if (duelCard != null) {
                            CardHolder holder = duelCard.getCardHolder();
                            CardPosition cardPosition = duelCard.getCardPosition();
                            if (cardPosition != null) {
                                if (holoZone.updateEntitiesWithCardPosition(serverLevel, holder, cardPosition))
                                    blockEntity.setChanged();
                            }
                        } else {
                            if (holoZone.updateEntities(serverLevel, null))
                                blockEntity.setChanged();
                        }
                    });
                }
            } else {
                // The inactive holo duel table just retrieves the oppLP variable from the active one so as to display it
                BlockEntity remoteBlockEntity = serverLevel.getBlockEntity(blockEntity.getLinkPos());
                if (remoteBlockEntity instanceof HoloDuelTileEntity linkBlockEntity) {
                    blockEntity.myLP = linkBlockEntity.getOppLP();
                    serverLevel.sendBlockUpdated(pos, state, state, 3);
                }
            }
        }
    }

    public int getMyLP() {
        return myLP;
    }

    public int getOppLP() {
        return oppLP;
    }
}