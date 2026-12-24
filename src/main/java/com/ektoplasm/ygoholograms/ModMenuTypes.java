package com.ektoplasm.ygoholograms;

import com.ektoplasm.ygoholograms.block.hologramduelblock.HologramDuelBlockContainer;
import com.ektoplasm.ygoholograms.block.hologramprojector.HologramProjectorMenu;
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
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, YgoHolograms.MOD_ID);

    public static final RegistryObject<MenuType<HologramDuelBlockContainer>> HOLOGRAM_DUEL_BLOCK_CONTAINER =
            MENUS.register("hologram_duel_block_container", () -> new MenuType<>((IContainerFactory<HologramDuelBlockContainer>) (id, playerInv, extraData) ->
                    new HologramDuelBlockContainer(ModMenuTypes.HOLOGRAM_DUEL_BLOCK_CONTAINER.get(), id, playerInv, extraData)));

    public static final RegistryObject<MenuType<HologramProjectorMenu>> HOLOGRAM_PROJECTOR_MENU =
            registerMenuType("hologram_projector_menu", HologramProjectorMenu::new);


    private static <T extends AbstractContainerMenu> RegistryObject<MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IForgeMenuType.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
