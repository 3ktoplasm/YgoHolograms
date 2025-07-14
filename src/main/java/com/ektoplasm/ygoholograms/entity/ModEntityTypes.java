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
    public static final float DEFAULT_MONSTER_WIDTH = 1.0f;
    public static final float DEFAULT_MONSTER_HEIGHT = 1.0f;
    public static final float DEFAULT_CARD_WIDTH = 1.5f;
    public static final float DEFAULT_CARD_HEIGHT = 0.2f;

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, YGOHolograms.MODID);

    public static RegistryObject<EntityType<MonsterHologramEntity>> newMonster(String name) {
        return ENTITY_TYPES.register(name,
                () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MISC)
                        .sized(DEFAULT_MONSTER_WIDTH, DEFAULT_MONSTER_HEIGHT)
                        .build(fromNamespaceAndPath(YGOHolograms.MODID, name).toString()));
    }

    public static RegistryObject<EntityType<CardHologramEntity>> newCard(String name) {
        return ENTITY_TYPES.register(name,
                () -> EntityType.Builder.of(CardHologramEntity::new, MobCategory.MISC)
                        .sized(DEFAULT_CARD_WIDTH, DEFAULT_CARD_HEIGHT)
                        .build(fromNamespaceAndPath(YGOHolograms.MODID, name).toString()));
    }

    // MONSTERS
    // LOB (LEGEND OF BLUES EYES WHITE DRAGON)
    public static final RegistryObject<EntityType<MonsterHologramEntity>> TRI_HORNED_DRAGON = newMonster("tri_horned_dragon");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> BLUE_EYES_WHITE_DRAGON = newMonster("blue_eyes_white_dragon");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> HITOTSU_ME_GIANT = newMonster("hitotsu_me_giant");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> FLAME_SWORDSMAN = newMonster("flame_swordsman");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> SKULL_SERVANT = newMonster("skull_servant");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> DARK_MAGICIAN = newMonster("dark_magician");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> GAIA_THE_FIERCE_KNIGHT = newMonster("gaia_the_fierce_knight");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> CELTIC_GUARDIAN = newMonster("celtic_guardian");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> BASIC_INSECT = newMonster("basic_insect");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> MAMMOTH_GRAVEYARD = newMonster("mammoth_graveyard");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> SILVER_FANG = newMonster("silver_fang");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> DARK_GRAY = newMonster("dark_gray");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> TRIAL_OF_NIGHTMARE = newMonster("trial_of_nightmare");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> NEMURIKO = newMonster("nemuriko");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> THE_13TH_GRAVE = newMonster("the_13th_grave");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> CHARUBIN_THE_FIRE_KNIGHT = newMonster("charubin_the_fire_knight");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> FLAME_MANIPULATOR = newMonster("flame_manipulator");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> MONSTER_EGG = newMonster("monster_egg");

    public static final RegistryObject<EntityType<MonsterHologramEntity>> PETIT_ANGEL = newMonster("petit_angel");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> BIG_EYE = newMonster("big_eye");

    public static final RegistryObject<EntityType<MonsterHologramEntity>> ZERA_THE_MANT = newMonster("zera_the_mant");


    // CARDS
    public static final RegistryObject<EntityType<CardHologramEntity>> NORMAL_MONSTER_CARD = newCard("normal_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> EFFECT_MONSTER_CARD = newCard("effect_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> FUSION_MONSTER_CARD = newCard("fusion_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> RITUAL_MONSTER_CARD = newCard("ritual_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> CARD_BACK = newCard("card_back");

    public static Map<Long, RegistryObject<EntityType<MonsterHologramEntity>>> YGO_MONSTERS = new HashMap<>();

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
        YGO_MONSTERS.put(40374923L, MAMMOTH_GRAVEYARD);
        YGO_MONSTERS.put(90357090L, SILVER_FANG);
        YGO_MONSTERS.put(9159938L, DARK_GRAY);
        YGO_MONSTERS.put(77827521L, TRIAL_OF_NIGHTMARE);
        YGO_MONSTERS.put(90963488L, NEMURIKO);
        YGO_MONSTERS.put(32864L, THE_13TH_GRAVE);
        YGO_MONSTERS.put(37421579L, CHARUBIN_THE_FIRE_KNIGHT);
        YGO_MONSTERS.put(34460851L, FLAME_MANIPULATOR);
        YGO_MONSTERS.put(36121917L, MONSTER_EGG);

        YGO_MONSTERS.put(38142739L, PETIT_ANGEL);
        YGO_MONSTERS.put(16768387L, BIG_EYE);

        YGO_MONSTERS.put(69123138L, ZERA_THE_MANT);

        ENTITY_TYPES.register(eventBus);
    }
}
