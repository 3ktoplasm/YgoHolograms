package com.ektoplasm.ygoholograms.block.entity;

import com.ektoplasm.ygoholograms.screen.ModMenuTypes;
import de.cas_ual_ty.ydm.YdmContainerTypes;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.duel.DuelManager;
import de.cas_ual_ty.ydm.duel.block.DuelBlockContainer;
import de.cas_ual_ty.ydm.duel.block.DuelTileEntity;
import de.cas_ual_ty.ydm.duel.network.DuelMessageHeader;
import de.cas_ual_ty.ydm.duel.network.DuelMessageHeaders;
import de.cas_ual_ty.ydm.duel.playfield.DuelCard;
import de.cas_ual_ty.ydm.duel.playfield.Zone;
import de.cas_ual_ty.ydm.duel.playfield.ZoneOwner;
import de.cas_ual_ty.ydm.duel.playfield.ZoneTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public class HoloDuelTileEntity extends DuelTileEntity { //BlockEntity implements MenuProvider {
    public DuelManager duelManager;
    public List<HologramZone> holoZones;
    public List<Byte> matchingZoneIds;
    public boolean test = false;

    public HoloDuelTileEntity(BlockEntityType<? extends HoloDuelTileEntity> tileEntityType, BlockPos pos, BlockState state)
    {
        super(tileEntityType, pos, state);
        duelManager = null;
    }

    @Override
    public void setLevel(Level world)
    {
        super.setLevel(world);

        // world is still null at constructor, so we gotta do this here
        duelManager = createDuelManager();

        // Create hologram zones
        int NUMBER_OF_ZONES = 10;
        holoZones = new ArrayList<>(NUMBER_OF_ZONES);
        matchingZoneIds = new ArrayList<>(NUMBER_OF_ZONES);
        Direction facingDirection = getBlockState().getValue(HorizontalDirectionalBlock.FACING);
        byte zoneId = 0;
        byte stI = 0;
        byte mI = 0;
        for (Zone zone : duelManager.getPlayField().getZones()) {
            if (zone.getOwner() != ZoneOwner.PLAYER1) continue;
            if (zone.getType() == ZoneTypes.SPELL_TRAP.get()) {
                Vec3i frontalDisplacement = facingDirection.getNormal().multiply(6);
                Vec3i lateralDisplacement = facingDirection.getCounterClockWise().getNormal().multiply(3 * (stI++ - 2));
                holoZones.add(new SpellTrapHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
                matchingZoneIds.add(zone.index);
            } else if (zone.getType() == ZoneTypes.MONSTER.get()) {
                Vec3i frontalDisplacement = facingDirection.getNormal().multiply(3);
                Vec3i lateralDisplacement = facingDirection.getCounterClockWise().getNormal().multiply(3 * (mI++ - 2));
                holoZones.add(new MonsterHologramZone(zoneId++, getBlockPos().offset(frontalDisplacement).offset(lateralDisplacement), facingDirection.toYRot()));
                matchingZoneIds.add(zone.index);
            }
        }
    }

//    public DuelManager createDuelManager()
//    {
//        return new DuelManager(level.isClientSide, this::createHeader);
//    }
//
//    public DuelMessageHeader createHeader()
//    {
//        return new HoloTileEntityHeader(HoloDuelMessageHeaders.TILE_ENTITY.get(), getBlockPos());
//    }
//
//    @Override
//    public AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player)
//    {
//        return new HoloDuelBlockContainer(ModMenuTypes.HOLO_DUEL_BLOCK_CONTAINER.get(), id, playerInv, worldPosition);
//    }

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
//            serverLevel.getPlayers(p -> true).forEach(p -> {
//                        blockEntity.duelManager.getPlayField().getZones().forEach(zone -> {
//                            p.displayClientMessage(Component.literal(String.valueOf(zone.index)), false);
//                            zone.cardsList.forEach(c -> {
//                                p.displayClientMessage(Component.literal(c.getCardHolder().getCard().name), false);
//                            });
//                        });
//                    });
//            blockEntity.test = !blockEntity.test;
//            serverLevel.getPlayers(p -> true).forEach(p -> {
//                p.displayClientMessage(Component.literal(String.valueOf(blockEntity.test)), false);
//                    });
            blockEntity.getHoloZones().forEach(holoZone -> {
                byte zoneId = blockEntity.getMatchingZoneIds().get(holoZone.getZoneId());
                DuelCard duelCard = blockEntity.duelManager.getPlayField().getZones().get(zoneId).getTopCardSafely();
                CardHolder holder;
                if (duelCard != null) {
                    holder = duelCard.getCardHolder();
                } else {
                    holder = null;
                }
//                serverLevel.getPlayers(p -> true).forEach(p -> {
//                    p.displayClientMessage(Component.literal(holoZone.getPos().toString()), false);
//                    p.displayClientMessage(Component.literal(String.valueOf(holoZone.getZoneId())), false);
//                    p.displayClientMessage(Component.literal(String.valueOf(zoneId)), false);
//                    p.displayClientMessage(Component.literal(blockEntity.duelManager.getPlayField().getZones().get(zoneId).getType().toString()), false);
//                    if (duelCard == null)
//                        p.displayClientMessage(Component.literal("duelCard = null"), false);
//                    else
//                        p.displayClientMessage(Component.literal(holder.getCard().name), false);
//                });
                if (holoZone.updateEntitiesWithItem((ServerLevel) level, holder)) {
                    blockEntity.setChanged();
                }
            });
        } else {
            blockEntity.getHoloZones().forEach(holoZone -> {
                byte zoneId = blockEntity.getMatchingZoneIds().get(holoZone.getZoneId());
                DuelCard duelCard = blockEntity.duelManager.getPlayField().getZones().get(zoneId).getTopCardSafely();
                CardHolder holder;
                if (duelCard != null) {
                    holder = duelCard.getCardHolder();
                    System.out.println(holder.getCard().name);
                } else {
                    holder = null;
                    System.out.println("null");
                }
            });

        }}
}