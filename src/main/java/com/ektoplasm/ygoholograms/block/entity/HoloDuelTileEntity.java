package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.screen.HoloDuelBlockContainer;
import com.ektoplasm.ygoholograms.screen.ModMenuTypes;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.DuelManager;
import de.cas_ual_ty.ydm.duel.PlayerRole;
import de.cas_ual_ty.ydm.duel.block.DuelTileEntity;
import de.cas_ual_ty.ydm.duel.playfield.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class HoloDuelTileEntity extends DuelTileEntity { //BlockEntity implements MenuProvider {
    private List<HologramZone> holoZones;
    private List<HologramZone> P1HoloZones;
    private List<HologramZone> P2HoloZones;
    private ZoneOwner sidePlayer = ZoneOwner.PLAYER1;
    private List<Byte> matchingZoneIds;

    public HoloDuelTileEntity(BlockEntityType<? extends HoloDuelTileEntity> tileEntityType, BlockPos pos, BlockState state)
    {
        super(tileEntityType, pos, state);
        duelManager = null;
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

        // world is still null at constructor, so we gotta do this here
        duelManager = createDuelManager();

        // Create hologram zones
        int NUMBER_OF_ZONES = 12;
        holoZones = new ArrayList<>(NUMBER_OF_ZONES);
        P1HoloZones = new ArrayList<>(NUMBER_OF_ZONES);
        P2HoloZones = new ArrayList<>(NUMBER_OF_ZONES);
        matchingZoneIds = new ArrayList<>(NUMBER_OF_ZONES);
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
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    MonsterHologramZone holoZone = new MonsterHologramZone(zoneId++, getHZPos(mI1++, getBlockPos(), facingDirection, 1, true), facingDirection.toYRot());
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    FieldHologramZone holoZone = new FieldHologramZone(zoneId++, getHZPos((byte)5, getBlockPos(), facingDirection, 1, true), facingDirection.toYRot());
                    holoZones.add(holoZone);
                    P1HoloZones.add(holoZone);
                    matchingZoneIds.add(zone.index);
                }
            } else if (zone.getOwner() == ZoneOwner.PLAYER2) {
                if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                    SpellTrapHologramZone holoZone = new SpellTrapHologramZone(zoneId++, getHZPos(stI2++, getBlockPos(), facingDirection, 2, false), facingDirection.getOpposite().toYRot());
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    MonsterHologramZone holoZone = new MonsterHologramZone(zoneId++, getHZPos(mI2++, getBlockPos(), facingDirection, 1, false), facingDirection.getOpposite().toYRot());
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    FieldHologramZone holoZone = new FieldHologramZone(zoneId++, getHZPos((byte)5, getBlockPos(), facingDirection, 1, false), facingDirection.getOpposite().toYRot());
                    holoZones.add(holoZone);
                    P2HoloZones.add(holoZone);
                    matchingZoneIds.add(zone.index);
                }
            }
        }
    }

    public List<HologramZone> getHoloZones() {
        return holoZones;
    }

    public List<Byte> getMatchingZoneIds() {
        return matchingZoneIds;
    }

    @Override
    public Component getDisplayName()
    {
        return Component.literal("Holo Duel");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new HoloDuelBlockContainer(ModMenuTypes.HOLO_DUEL_BLOCK_CONTAINER.get(), id, playerInv, this.worldPosition);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, HoloDuelTileEntity blockEntity) {
        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) level;

            // Switch holograms' side if it changed depending on where the players are in the 3d world
            if (blockEntity.duelManager != null && blockEntity.duelManager.player1 != null && blockEntity.duelManager.player2 != null) {
                double P1Dist = pos.distSqr(blockEntity.duelManager.player1.getOnPos().above());
                double P2Dist = pos.distSqr(blockEntity.duelManager.player2.getOnPos().above());
                if ((P1Dist < P2Dist && blockEntity.getSidePlayer() != ZoneOwner.PLAYER1) || (P1Dist > P2Dist && blockEntity.getSidePlayer() != ZoneOwner.PLAYER2)) {
                    boolean P1Side = P1Dist < P2Dist;
                    blockEntity.setSidePlayer(P1Side? ZoneOwner.PLAYER1 : ZoneOwner.PLAYER2);
                    Direction facingDirection = state.getValue(HorizontalDirectionalBlock.FACING).getOpposite();
                    byte stI1 = 0;
                    byte mI1 = 0;
                    float yRot1 = P1Side? facingDirection.toYRot() : facingDirection.getOpposite().toYRot();
                    for (HologramZone holoZone : blockEntity.P1HoloZones) {
                        holoZone.killEntities(serverLevel);
                        if (holoZone instanceof SpellTrapHologramZone) {
                            holoZone.setPos(getHZPos(stI1++, blockEntity.getBlockPos(), facingDirection, 2, P1Side));
                        } else if (holoZone instanceof MonsterHologramZone) {
                            holoZone.setPos(getHZPos(mI1++, blockEntity.getBlockPos(), facingDirection, 1, P1Side));
                        } else if (holoZone instanceof FieldHologramZone) {
                            holoZone.setPos(getHZPos((byte)5, blockEntity.getBlockPos(), facingDirection, 1, P1Side));
                        }
                        holoZone.setyRot(yRot1);
                    }
                    byte stI2 = 0;
                    byte mI2 = 0;
                    float yRot2 = P1Side? facingDirection.getOpposite().toYRot() : facingDirection.toYRot();
                    for (HologramZone holoZone : blockEntity.P2HoloZones) {
                        holoZone.killEntities(serverLevel);
                        if (holoZone instanceof SpellTrapHologramZone) {
                            holoZone.setPos(getHZPos(stI2++, blockEntity.getBlockPos(), facingDirection, 2, !P1Side));
                        } else if (holoZone instanceof MonsterHologramZone) {
                            holoZone.setPos(getHZPos(mI2++, blockEntity.getBlockPos(), facingDirection, 1, !P1Side));
                        } else if (holoZone instanceof FieldHologramZone) {
                            holoZone.setPos(getHZPos((byte)5, blockEntity.getBlockPos(), facingDirection, 1, !P1Side));
                        }
                        holoZone.setyRot(yRot2);
                    }
                }
            }

            // Update hologram entities
            blockEntity.getHoloZones().forEach(holoZone -> {
                byte zoneId = blockEntity.getMatchingZoneIds().get(holoZone.getZoneId());
                Zone zone = blockEntity.duelManager.getPlayField().getZones().get(zoneId);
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
    }

    public ZoneOwner getSidePlayer() {
        return sidePlayer;
    }

    public void setSidePlayer(ZoneOwner sidePlayer) {
        this.sidePlayer = sidePlayer;
    }
}