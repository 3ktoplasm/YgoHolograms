package com.ektoplasm.ygoholograms.screen;

import com.ektoplasm.ygoholograms.YGOHolograms;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.network.IContainerFactory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, YGOHolograms.MOD_ID);

    public static final RegistryObject<MenuType<HologramProjectorMenu>> HOLOGRAM_PROJECTOR_MENU =
            registerMenuType("hologram_projector_menu", HologramProjectorMenu::new);

//    public static final RegistryObject<MenuType<HoloDuelBlockContainer>> HOLO_DUEL_BLOCK_CONTAINER =
//            registerMenuType("holo_duel_block_container",
//                    (IContainerFactory<HoloDuelBlockContainer>) (id, playerInv, extraData) ->
//                            new HoloDuelBlockContainer(ModMenuTypes.HOLO_DUEL_BLOCK_CONTAINER.get(), id, playerInv, extraData));
    public static final RegistryObject<MenuType<HoloDuelBlockContainer>> HOLO_DUEL_BLOCK_CONTAINER =
        MENUS.register("holo_duel_block_container", () -> new MenuType<>((IContainerFactory<HoloDuelBlockContainer>) (id, playerInv, extraData) ->
                new HoloDuelBlockContainer(ModMenuTypes.HOLO_DUEL_BLOCK_CONTAINER.get(), id, playerInv, extraData)));


    private static <T extends AbstractContainerMenu> RegistryObject<MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IForgeMenuType.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
