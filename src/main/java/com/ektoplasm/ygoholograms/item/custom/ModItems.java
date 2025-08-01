package com.ektoplasm.ygoholograms.item.custom;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.ModEntityTypes;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, YGOHolograms.MODID);

//    public static final RegistryObject<Item> PETIT_ANGEL_SPAWN_EGG = ITEMS.register("petit_angel_spawn_egg",
//            () -> new ForgeSpawnEggItem(ModEntityTypes.PETIT_ANGEL, 0xefc7ac, 0x59c1f1,
//                    new Item.Properties().tab(CreativeModeTab.TAB_MISC)));
//
//    public static final RegistryObject<Item> BIG_EYE_SPAWN_EGG = ITEMS.register("big_eye_spawn_egg",
//            () -> new ForgeSpawnEggItem(ModEntityTypes.BIG_EYE, 0xdb6773, 0x95b840,
//                    new Item.Properties().tab(CreativeModeTab.TAB_MISC)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
