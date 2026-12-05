package com.ektoplasm.ygoholograms.block.hologramprojector;

import de.cas_ual_ty.ydm.YdmItems;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.NotNull;

public class CardSlot extends SlotItemHandler {
    public CardSlot(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
        super(itemHandler, index, xPosition, yPosition);
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return stack.is(YdmItems.CARD.get());
    }
}
