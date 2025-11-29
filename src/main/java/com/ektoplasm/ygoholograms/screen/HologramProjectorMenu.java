package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.block.ModBlocks;
import com.ektoplasm.ygoholograms.block.entity.FieldHologramZone;
import com.ektoplasm.ygoholograms.block.entity.HologramProjectorEntity;
import com.ektoplasm.ygoholograms.block.entity.MonsterHologramZone;
import com.ektoplasm.ygoholograms.block.entity.SpellTrapHologramZone;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.SlotItemHandler;

import java.util.ArrayList;

public class HologramProjectorMenu extends AbstractContainerMenu {

    private final HologramProjectorEntity blockEntity;
    private final Level level;
    private ArrayList<ScreenZone> screenZones;

    public HologramProjectorMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
        this(id, inv, inv.player.level.getBlockEntity(extraData.readBlockPos()));
    }

    public HologramProjectorMenu(int id, Inventory inv, BlockEntity entity) {
        super (ModMenuTypes.HOLOGRAM_PROJECTOR_MENU.get(), id);
        checkContainerSize(inv, 1);
        blockEntity = (HologramProjectorEntity) entity;
        this.level = inv.player.level;
        addPlayerInventory(inv);
        addPlayerHotbar(inv);

        // Calculate positions of each zone on the menu and create associated buttons
        screenZones = new ArrayList<>(getBlockEntity().getZones().size());
        blockEntity.getZones().forEach(zone -> {
            if (zone instanceof MonsterHologramZone monsterZone) {
                int xSlot = 80 + 18 * (zone.getZoneId() - 2);
                int ySlot = 36;
                MonsterScreenZone screenZone = new MonsterScreenZone(monsterZone, xSlot, ySlot, getBlockEntity().getBlockPos());
                screenZones.add(screenZone);
            } else if (zone instanceof SpellTrapHologramZone stZone) {
                int xSlot = 80 + 18 * (stZone.getZoneId() - 7);
                int ySlot = 54;
                SpellTrapScreenZone screenZone = new SpellTrapScreenZone(stZone, xSlot, ySlot, getBlockEntity().getBlockPos());
                screenZones.add(screenZone);
            } else if (zone instanceof FieldHologramZone fieldZone) {
                int xSlot = 80 + 18 * (-3);
                int ySlot = 36;
                FieldScreenZone screenZone = new FieldScreenZone(fieldZone, xSlot, ySlot, getBlockEntity().getBlockPos());
                screenZones.add(screenZone);
            }
        });

        this.blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(handler -> {
            // Add slots for monster zones and spell&trap zones
            screenZones.forEach(screenZone -> {
                this.addSlot(new SlotItemHandler(handler, screenZone.getZone().getZoneId(), screenZone.xSlot, screenZone.ySlot));
            });
        });
    }

    public HologramProjectorEntity getBlockEntity() {
        return this.blockEntity;
    }

    public ArrayList<ScreenZone> getScreenZones() {
        return this.screenZones;
    }

    // CREDIT GOES TO: diesieben07 | https://github.com/diesieben07/SevenCommons
    // must assign a slot number to each of the slots used by the GUI.
    // For this container, we can see both the tile inventory's slots as well as the player inventory slots and the hotbar.
    // Each time we add a Slot to the container, it automatically increases the slotIndex, which means
    //  0 - 8 = hotbar slots (which will map to the InventoryPlayer slot numbers 0 - 8)
    //  9 - 35 = player inventory slots (which map to the InventoryPlayer slot numbers 9 - 35)
    //  36 - 44 = TileInventory slots, which map to our TileEntity slot numbers 0 - 8)
    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int TE_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;

    // THIS YOU HAVE TO DEFINE!
    private static final int TE_INVENTORY_SLOT_COUNT = 11;  // must be the number of slots you have!

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        Slot sourceSlot = slots.get(index);
        if (sourceSlot == null || !sourceSlot.hasItem()) return ItemStack.EMPTY;  //EMPTY_ITEM
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        // Check if the slot clicked is one of the vanilla container slots
        if (index < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {
            // This is a vanilla container slot so merge the stack into the tile inventory
            if (!moveItemStackTo(sourceStack, TE_INVENTORY_FIRST_SLOT_INDEX, TE_INVENTORY_FIRST_SLOT_INDEX
                    + TE_INVENTORY_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;  // EMPTY_ITEM
            }
        } else if (index < TE_INVENTORY_FIRST_SLOT_INDEX + TE_INVENTORY_SLOT_COUNT) {
            // This is a TE slot so merge the stack into the players inventory
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            System.out.println("Invalid slotIndex:" + index);
            return ItemStack.EMPTY;
        }
        // If stack size == 0 (the entire stack was moved) set slot contents to null
        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(playerIn, sourceStack);
        return copyOfSourceStack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()),
                pPlayer, ModBlocks.HOLOGRAM_PROJECTOR.get());
    }

    private void addPlayerInventory(Inventory inventory) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                this.addSlot(new Slot(inventory, j + i * 9 + 9, 8 + j * 18, 95 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory inventory) {
        for (int i = 0; i < 9; i++) {
            this.addSlot(new Slot(inventory, i, 8 + i * 18, 153));
        }
    }
}
