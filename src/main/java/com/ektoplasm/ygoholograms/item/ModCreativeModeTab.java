package com.ektoplasm.ygoholograms.item;

import com.ektoplasm.ygoholograms.block.ModBlocks;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTab {
    public static final CreativeModeTab HOLOGRAM_TAB = new CreativeModeTab("hologramtab") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModBlocks.HOLOGRAM_PROJECTOR.get().asItem());
        }
    };
}
