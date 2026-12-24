package com.ektoplasm.ygoholograms;

import com.ektoplasm.ygoholograms.block.hologramduelblock.HologramDuelBlock;
import com.ektoplasm.ygoholograms.block.hologramprojector.HologramProjector;
import de.cas_ual_ty.ydm.YDM;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, YgoHolograms.MOD_ID);

    public static final RegistryObject<Block> HOLOGRAM_DUEL_TABLE = registerBlock("hologram_duel_table",
            () -> new HologramDuelBlock(Block.Properties.of(Material.METAL, MaterialColor.METAL)
                    .strength(5.0F, 6.0F).sound(SoundType.METAL), Shapes.or(
                    Block.box(4, 3, 4, 12, 12.5, 12),
                    Block.box(1, 0, 1, 15, 3, 15),
                    Block.box(0, 13, 0, 16, 15, 16),
                    Block.box(1, 12.5, 1, 15, 15.5, 15))), () -> YDM.ydmItemGroup);

    public static final RegistryObject<Block> HOLOGRAM_PROJECTOR = registerBlock("hologram_projector",
            () -> new HologramProjector(Block.Properties.of(Material.METAL, MaterialColor.METAL)
                    .strength(5.0F, 6.0F).sound(SoundType.METAL), Shapes.or(
                    Block.box(4, 3, 4, 12, 12.5, 12),
                    Block.box(1, 0, 1, 15, 3, 15),
                    Block.box(0, 13, 0, 16, 15, 16),
                    Block.box(1, 12.5, 1, 15, 15.5, 15))), () -> YDM.ydmItemGroup);

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block, Supplier<CreativeModeTab> tab) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn, tab);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block,
                                                                            Supplier<CreativeModeTab> tab) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(tab.get())));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
