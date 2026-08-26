package com.ektoplasm.ygoholograms.blockentity;

import com.ektoplasm.ygoholograms.screen.HoloDuelBlockContainer;
import com.ektoplasm.ygoholograms.screen.ModMenuTypes;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.DuelManager;
import de.cas_ual_ty.ydm.duel.block.DuelTileEntity;
import de.cas_ual_ty.ydm.duel.playfield.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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

    private ExtraMonsterHologramZone extraMonsterHoloZoneLeft;
    private ExtraMonsterHologramZone extraMonsterHoloZoneRight;

    private ZoneOwner sidePlayer = ZoneOwner.NONE;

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
        Direction facingDirection = getBlockState().getValue(HorizontalDirectionalBlock.FACING).getOpposite();
        byte zoneId = 0;
        byte stI1 = 0;
        byte mI1 = 0;
        byte stI2 = 0;
        byte mI2 = 0;
        for (Zone zone : duelManager.getPlayField().getZones()) {
            if (zone.getOwner() == ZoneOwner.PLAYER1) {
                if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                    SpellTrapHologramZone holoZone = new SpellTrapHologramZone(zoneId++, stI1++, getBlockPos(), facingDirection);
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    holoZone.setPfId(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    MonsterHologramZone holoZone = new MonsterHologramZone(zoneId++, mI1++, getBlockPos(), facingDirection);
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    holoZone.setPfId(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    FieldHologramZone holoZone = new FieldHologramZone(zoneId++, (byte)5, getBlockPos(), facingDirection);
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    holoZone.setPfId(zone.index);
                }
            } else if (zone.getOwner() == ZoneOwner.PLAYER2) {
                if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                    SpellTrapHologramZone holoZone = new SpellTrapHologramZone(zoneId++, stI2++, getBlockPos(), facingDirection);
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    holoZone.setPfId(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    MonsterHologramZone holoZone = new MonsterHologramZone(zoneId++, mI2++, getBlockPos(), facingDirection);
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    holoZone.setPfId(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    FieldHologramZone holoZone = new FieldHologramZone(zoneId++, (byte)5, getBlockPos(), facingDirection);
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    holoZone.setPfId(zone.index);
                }
            } else {
                if (zone.getType() == ZoneTypes.EXTRA_MONSTER_LEFT.get()) {
                    extraMonsterHoloZoneLeft = new ExtraMonsterHologramZone(zoneId++, (byte)3, getBlockPos(), facingDirection);
                    holoZones.add(extraMonsterHoloZoneLeft);
                    extraMonsterHoloZoneLeft.setPfId(zone.index);
                } else if (zone.getType() == ZoneTypes.EXTRA_MONSTER_RIGHT.get()) {
                    extraMonsterHoloZoneRight = new ExtraMonsterHologramZone(zoneId++, (byte)1, getBlockPos(), facingDirection);
                    holoZones.add(extraMonsterHoloZoneRight);
                    extraMonsterHoloZoneRight.setPfId(zone.index);
                }
            }
        }
    }

    public List<HologramZone> getHoloZones() {
        return holoZones;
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
                // Update life points to display
                if (blockEntity.getSidePlayer() == ZoneOwner.PLAYER1) {
                    blockEntity.myLP = blockEntity.duelManager.getPlayField().player1LP;
                    blockEntity.oppLP = blockEntity.duelManager.getPlayField().player2LP;
                } else {
                    blockEntity.myLP = blockEntity.duelManager.getPlayField().player2LP;
                    blockEntity.oppLP = blockEntity.duelManager.getPlayField().player1LP;
                }
                serverLevel.sendBlockUpdated(pos, state, state, 3);

                if (blockEntity.duelManager != null) {
                    // Switch holograms' side if it changed depending on where the players are in the 3D world
                    if (blockEntity.duelManager.player1 != null && blockEntity.duelManager.player2 != null) {
                        double P1Dist = pos.distSqr(blockEntity.duelManager.player1.getOnPos().above());
                        double P2Dist = pos.distSqr(blockEntity.duelManager.player2.getOnPos().above());
                        if ((P1Dist < P2Dist && blockEntity.getSidePlayer() != ZoneOwner.PLAYER1) || (P1Dist > P2Dist && blockEntity.getSidePlayer() != ZoneOwner.PLAYER2)) {
                            boolean P1Side = P1Dist < P2Dist;
                            blockEntity.setSidePlayer(P1Side ? ZoneOwner.PLAYER1 : ZoneOwner.PLAYER2);
                            for (HologramZone holoZone : blockEntity.P1HoloZones) {
                                holoZone.killEntities(serverLevel);
                                holoZone.setOnMasterSide(P1Side);
                                holoZone.setOwnedByMasterPlayer(P1Side);
                                holoZone.updatePosAndYRot();
                            }
                            for (HologramZone holoZone : blockEntity.P2HoloZones) {
                                holoZone.killEntities(serverLevel);
                                holoZone.setOnMasterSide(!P1Side);
                                holoZone.setOwnedByMasterPlayer(!P1Side);
                                holoZone.updatePosAndYRot();
                            }
                            blockEntity.extraMonsterHoloZoneLeft.killEntities(serverLevel);
                            blockEntity.extraMonsterHoloZoneLeft.setOnMasterSide(P1Side);
                            ZoneOwner zoneLeftOwner = blockEntity.duelManager.getPlayField().getZones().get(blockEntity.extraMonsterHoloZoneLeft.getPfId()).getOwner();
                            blockEntity.extraMonsterHoloZoneLeft.setOwnedByMasterPlayer(zoneLeftOwner == blockEntity.getSidePlayer());
                            blockEntity.extraMonsterHoloZoneLeft.updatePosAndYRot();

                            blockEntity.extraMonsterHoloZoneRight.killEntities(serverLevel);
                            blockEntity.extraMonsterHoloZoneRight.setOnMasterSide(P1Side);
                            ZoneOwner zoneRightOwner = blockEntity.duelManager.getPlayField().getZones().get(blockEntity.extraMonsterHoloZoneRight.getPfId()).getOwner();
                            blockEntity.extraMonsterHoloZoneRight.setOwnedByMasterPlayer(zoneRightOwner == blockEntity.getSidePlayer());
                            blockEntity.extraMonsterHoloZoneRight.updatePosAndYRot();
                        }
                    }

                    // If there is a card placed on an extra monster zone, make sure to orient the hologram
                    // in the correct direction to reflect the owner of the card
                    ZoneOwner zoneLeftOwner = blockEntity.duelManager.getPlayField().getZones().get(blockEntity.extraMonsterHoloZoneLeft.getPfId()).getOwner();
                    if (zoneLeftOwner != ZoneOwner.NONE && ((zoneLeftOwner == blockEntity.getSidePlayer()) != blockEntity.extraMonsterHoloZoneLeft.isOwnedByMasterPlayer())){
                        blockEntity.extraMonsterHoloZoneLeft.killEntities(serverLevel);
                        blockEntity.extraMonsterHoloZoneLeft.setOwnedByMasterPlayer(zoneLeftOwner == blockEntity.getSidePlayer());
                        blockEntity.extraMonsterHoloZoneLeft.updatePosAndYRot();
                    }
                    ZoneOwner zoneRightOwner = blockEntity.duelManager.getPlayField().getZones().get(blockEntity.extraMonsterHoloZoneRight.getPfId()).getOwner();
                    if (zoneRightOwner != ZoneOwner.NONE && ((zoneRightOwner == blockEntity.getSidePlayer()) != blockEntity.extraMonsterHoloZoneRight.isOwnedByMasterPlayer())) {
                        blockEntity.extraMonsterHoloZoneRight.killEntities(serverLevel);
                        blockEntity.extraMonsterHoloZoneRight.setOwnedByMasterPlayer(zoneRightOwner == blockEntity.getSidePlayer());
                        blockEntity.extraMonsterHoloZoneRight.updatePosAndYRot();
                    }

                    // Update hologram entities
                    blockEntity.getHoloZones().forEach(holoZone -> {
                        Zone zone = blockEntity.duelManager.getPlayField().getZones().get(holoZone.getPfId());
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