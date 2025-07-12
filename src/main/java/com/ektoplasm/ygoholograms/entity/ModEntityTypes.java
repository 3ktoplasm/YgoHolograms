package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class ModEntityTypes {
    public static final float DEFAULT_WIDTH = 0.8f;
    public static final float DEFAULT_HEIGHT = 0.8f;

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, YGOHolograms.MODID);

    public static final RegistryObject<EntityType<MonsterHologramEntity>> TRI_HORNED_DRAGON =
            ENTITY_TYPES.register("tri_horned_dragon",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(0.8f, 3.0f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "tri_horned_dragon").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> BLUE_EYES_WHITE_DRAGON =
            ENTITY_TYPES.register("blue_eyes_white_dragon",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(0.8f, 3.0f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "blue_eyes_white_dragon").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> HITOTSU_ME_GIANT =
            ENTITY_TYPES.register("hitotsu_me_giant",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "hitotsu_me_giant").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> PETIT_ANGEL =
            ENTITY_TYPES.register("petit_angel",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 14 pixels, maybe pixels/20 + 0.3
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "petit_angel").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> BIG_EYE =
            ENTITY_TYPES.register("big_eye",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "big_eye").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> FLAME_SWORDSMAN =
            ENTITY_TYPES.register("flame_swordsman",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "flame_swordsman").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> SKULL_SERVANT =
            ENTITY_TYPES.register("skull_servant",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "skull_servant").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> DARK_MAGICIAN =
            ENTITY_TYPES.register("dark_magician",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "dark_magician").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> GAIA_THE_FIERCE_KNIGHT =
            ENTITY_TYPES.register("gaia_the_fierce_knight",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "gaia_the_fierce_knight").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> CELTIC_GUARDIAN =
            ENTITY_TYPES.register("celtic_guardian",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "celtic_guardian").toString()));

    public static final RegistryObject<EntityType<MonsterHologramEntity>> BASIC_INSECT =
            ENTITY_TYPES.register("basic_insect",
                    () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                            .sized(DEFAULT_WIDTH, DEFAULT_HEIGHT) // Height = 29 pixels
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "basic_insect").toString()));


    public static final RegistryObject<EntityType<CardHologramEntity>> NORMAL_MONSTER_CARD =
            ENTITY_TYPES.register("normal_monster_card",
                    () -> EntityType.Builder.of(CardHologramEntity::new, MobCategory.MISC)
                            .sized(0.8f, 0.1f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "normal_monster_card").toString()));

    public static final RegistryObject<EntityType<CardHologramEntity>> CARD_BACK =
            ENTITY_TYPES.register("card_back",
                    () -> EntityType.Builder.of(CardHologramEntity::new, MobCategory.MISC)
                            .sized(0.8f, 0.1f)
                            .build(fromNamespaceAndPath(YGOHolograms.MODID, "card_back").toString()));

    public static Map<Long, RegistryObject<?>> YGO_MONSTERS = new HashMap<>();

    public static void register(IEventBus eventBus) {
        YGO_MONSTERS.put(39111158L, TRI_HORNED_DRAGON);
        YGO_MONSTERS.put(89631139L, BLUE_EYES_WHITE_DRAGON);
        YGO_MONSTERS.put(76184692L, HITOTSU_ME_GIANT);
        YGO_MONSTERS.put(45231177L, FLAME_SWORDSMAN);
        YGO_MONSTERS.put(32274490L, SKULL_SERVANT);
        YGO_MONSTERS.put(46986414L, DARK_MAGICIAN);
        YGO_MONSTERS.put(6368038L, GAIA_THE_FIERCE_KNIGHT);
        YGO_MONSTERS.put(91152256L, CELTIC_GUARDIAN);
        YGO_MONSTERS.put(89091579L, BASIC_INSECT);

        YGO_MONSTERS.put(38142739L, PETIT_ANGEL);
        YGO_MONSTERS.put(16768387L, BIG_EYE);
        ENTITY_TYPES.register(eventBus);
    }
}
