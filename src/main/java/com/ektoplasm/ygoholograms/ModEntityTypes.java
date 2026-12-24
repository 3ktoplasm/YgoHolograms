package com.ektoplasm.ygoholograms;

import com.ektoplasm.ygoholograms.entity.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.MonsterHologramEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class ModEntityTypes {
    public static final float DEFAULT_MONSTER_WIDTH = 0.75f;
    public static final float DEFAULT_MONSTER_HEIGHT = 2.0f;
    public static final float DEFAULT_CARD_WIDTH = 1.0f;
    public static final float DEFAULT_CARD_HEIGHT = 0.2f;
    public static final float DEFAULT_VERTICAL_CARD_WIDTH = 1.0f;
    public static final float DEFAULT_VERTICAL_CARD_HEIGHT = 3.0f;

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, YgoHolograms.MOD_ID);

    public static RegistryObject<EntityType<CardHologramEntity>> YGO_CARD =
            ENTITY_TYPES.register("ygo_card",
                    () -> EntityType.Builder.of((EntityType<CardHologramEntity> pEntityType, Level pLevel) ->
                                    new CardHologramEntity(pEntityType, pLevel), MobCategory.MISC)
                            .sized(DEFAULT_CARD_WIDTH, DEFAULT_CARD_HEIGHT)
                            .build(fromNamespaceAndPath(YgoHolograms.MOD_ID, "ygo_card").toString()));

    public static RegistryObject<EntityType<CardHologramEntity>> YGO_CARD_VERTICAL =
            ENTITY_TYPES.register("ygo_card_vertical",
                    () -> EntityType.Builder.of((EntityType<CardHologramEntity> pEntityType, Level pLevel) ->
                                    new CardHologramEntity(pEntityType, pLevel, true), MobCategory.MISC)
                            .sized(DEFAULT_VERTICAL_CARD_WIDTH, DEFAULT_VERTICAL_CARD_HEIGHT)
                            .build(fromNamespaceAndPath(YgoHolograms.MOD_ID, "ygo_card_vertical").toString()));

    public static RegistryObject<EntityType<MonsterHologramEntity>> YGO_MONSTER =
            ENTITY_TYPES.register("ygo_monster",
                () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MONSTER)
                .sized(DEFAULT_MONSTER_WIDTH, DEFAULT_MONSTER_HEIGHT)
                            .build(fromNamespaceAndPath(YgoHolograms.MOD_ID, "ygo_monster").toString()));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
