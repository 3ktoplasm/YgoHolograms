package com.ektoplasm.ygoholograms;

import com.ektoplasm.ygoholograms.block.ModBlocks;
import com.ektoplasm.ygoholograms.block.holoduelblock.HoloDuelTileEntity;
import com.ektoplasm.ygoholograms.block.hologramprojector.HologramProjectorEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, YGOHolograms.MOD_ID);

    public static final RegistryObject<BlockEntityType<HologramProjectorEntity>> HOLOGRAM_PROJECTOR =
            BLOCK_ENTITIES.register("hologram_projector", () ->
                    BlockEntityType.Builder.of(HologramProjectorEntity::new,
                            ModBlocks.HOLOGRAM_PROJECTOR.get()).build(null));

    public static final RegistryObject<BlockEntityType<HoloDuelTileEntity>> HOLO_DUEL =
            BLOCK_ENTITIES.register("holo_duel",
                    () -> BlockEntityType.Builder.of((pos, state) ->
                            new HoloDuelTileEntity(ModBlockEntities.HOLO_DUEL.get(), pos, state), ModBlocks.HOLO_DUEL_TABLE.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
