package com.ektoplasm.ygoholograms.block.entity;

import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.DuelManager;
import de.cas_ual_ty.ydm.duel.block.DuelTileEntity;
import de.cas_ual_ty.ydm.duel.playfield.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public class HoloDuelTileEntity extends DuelTileEntity { //BlockEntity implements MenuProvider {
    public List<HologramZone> holoZones;
    public List<Byte> matchingZoneIds;
    public boolean test = false;

    public HoloDuelTileEntity(BlockEntityType<? extends HoloDuelTileEntity> tileEntityType, BlockPos pos, BlockState state)
    {
        super(tileEntityType, pos, state);
        duelManager = null;
    }

    @Override
    public DuelManager createDuelManager() {
        return new HoloDuelManager(this.level.isClientSide, this::createHeader);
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
                    Vec3i frontalDisplacement = facingDirection.getNormal().multiply(-9);
                    Vec3i lateralDisplacement = facingDirection.getCounterClockWise().getNormal().multiply(3 * (stI1++ - 2));
                    holoZones.add(new SpellTrapHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    Vec3i frontalDisplacement = facingDirection.getNormal().multiply(-6);
                    Vec3i lateralDisplacement = facingDirection.getCounterClockWise().getNormal().multiply(3 * (mI1++ - 2));
                    holoZones.add(new MonsterHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    Vec3i frontalDisplacement = facingDirection.getNormal().multiply(-6);
                    Vec3i lateralDisplacement = facingDirection.getCounterClockWise().getNormal().multiply(3 * 3);
                    holoZones.add(new FieldHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
                    matchingZoneIds.add(zone.index);
                }
            } else if (zone.getOwner() == ZoneOwner.PLAYER2) {
                if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                    Vec3i frontalDisplacement = facingDirection.getNormal().multiply(9);
                    Vec3i lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * (stI2++ - 2));
                    holoZones.add(new SpellTrapHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.getOpposite().toYRot()));
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                    Vec3i frontalDisplacement = facingDirection.getNormal().multiply(6);
                    Vec3i lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * (mI2++ - 2));
                    holoZones.add(new MonsterHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.getOpposite().toYRot()));
                    matchingZoneIds.add(zone.index);
                } else if (zone.getType() == ZoneTypes.FIELD_SPELL.get()) {
                    Vec3i frontalDisplacement = facingDirection.getNormal().multiply(6);
                    Vec3i lateralDisplacement = facingDirection.getClockWise().getNormal().multiply(3 * 3);
                    holoZones.add(new FieldHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.getOpposite().toYRot()));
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

    public static void tick(Level level, BlockPos pos, BlockState state, HoloDuelTileEntity blockEntity) {
        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) level;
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
}