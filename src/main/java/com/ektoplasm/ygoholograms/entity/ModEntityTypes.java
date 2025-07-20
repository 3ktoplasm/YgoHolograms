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
    public static final float DEFAULT_MONSTER_HEIGHT = 3.0f;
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
    public static final RegistryObject<EntityType<MonsterHologramEntity>> FIREGRASS = newMonster("firegrass");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> DARKFIRE_DRAGON = newMonster("darkfire_dragon");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> DARK_KING_OF_THE_ABYSS = newMonster("dark_king_of_the_abyss");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> FIEND_REFLECTION_2 = newMonster("fiend_reflection_2");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> FUSIONIST = newMonster("fusionist");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> TURTLE_TIGER = newMonster("turtle_tiger");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> PETIT_DRAGON = newMonster("petit_dragon");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> PETIT_ANGEL = newMonster("petit_angel");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> HINOTAMA_SOUL = newMonster("hinotama_soul");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> AQUA_MADOOR = newMonster("aqua_madoor");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> KAGEMUSHA_OF_THE_BLUE_FLAME = newMonster("kagemusha_of_the_blue_flame");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> FLAME_GHOST = newMonster("flame_ghost");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> TWO_MOUTH_DARKRULER = newMonster("two_mouth_darkruler");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> DISSOLVEROCK = newMonster("dissolverock");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> ROOT_WATER = newMonster("root_water");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> THE_FURIOUS_SEA_KING = newMonster("the_furious_sea_king");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> GREEN_PHANTOM_KING = newMonster("green_phantom_king");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> RAY_TEMPERATURE = newMonster("ray_temperature");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> KING_FOG = newMonster("king_fog");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> MYSTICAL_SHEEP_2 = newMonster("mystical_sheep_2");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> MASAKI_THE_LEGENDARY_SWORDSMAN = newMonster("masaki_the_legendary_swordsman");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> KURAMA = newMonster("kurama");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> MYSTICAL_ELF = newMonster("mystical_elf");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> TYHONE = newMonster("tyhone");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> BEAVER_WARRIOR = newMonster("beaver_warrior");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> CURSE_OF_DRAGON = newMonster("curse_of_dragon");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> KARBONALA_WARRIOR = newMonster("karbonala_warrior");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> GIANT_SOLDIER_OF_STONE = newMonster("giant_soldier_of_stone");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> URABY = newMonster("uraby");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> RED_EYES_BLACK_DRAGON = newMonster("red_eyes_black_dragon");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> REAPER_OF_THE_CARDS = newMonster("reaper_of_the_cards");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> WITTY_PHANTOM = newMonster("witty_phantom");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> LARVAS = newMonster("larvas");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> HARD_ARMOR = newMonster("hard_armor");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> MAN_EATER = newMonster("man_eater");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> M_WARRIOR_1 = newMonster("m_warrior_1");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> M_WARRIOR_2 = newMonster("m_warrior_2");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> SPIRIT_OF_THE_HARP = newMonster("spirit_of_the_harp");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> ARMAILL = newMonster("armaill");
    public static final RegistryObject<EntityType<MonsterHologramEntity>> TERRA_THE_TERRIBLE = newMonster("terra_the_terrible");

    public static final RegistryObject<EntityType<MonsterHologramEntity>> BIG_EYE = newMonster("big_eye");

    public static final RegistryObject<EntityType<MonsterHologramEntity>> ZERA_THE_MANT = newMonster("zera_the_mant");


    // CARDS
    public static final RegistryObject<EntityType<CardHologramEntity>> NORMAL_MONSTER_CARD = newCard("normal_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> EFFECT_MONSTER_CARD = newCard("effect_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> FUSION_MONSTER_CARD = newCard("fusion_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> RITUAL_MONSTER_CARD = newCard("ritual_monster_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> SPELL_CARD = newCard("spell_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> TRAP_CARD = newCard("trap_card");
    public static final RegistryObject<EntityType<CardHologramEntity>> SPELL_CARD_VERTICAL = newCard("spell_card_vertical");
    public static final RegistryObject<EntityType<CardHologramEntity>> TRAP_CARD_VERTICAL = newCard("trap_card_vertical");
    public static final RegistryObject<EntityType<CardHologramEntity>> NORMAL_MONSTER_CARD_VERTICAL = newCard("normal_monster_card_vertical");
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
        YGO_MONSTERS.put(53293545L, FIREGRASS);
        YGO_MONSTERS.put(17881964L, DARKFIRE_DRAGON);
        YGO_MONSTERS.put(53375573L, DARK_KING_OF_THE_ABYSS);
        YGO_MONSTERS.put(2863439L, FIEND_REFLECTION_2);
        YGO_MONSTERS.put(1641882L, FUSIONIST);
        YGO_MONSTERS.put(37313348L, TURTLE_TIGER);
        YGO_MONSTERS.put(75356564L, PETIT_DRAGON);
        YGO_MONSTERS.put(38142739L, PETIT_ANGEL);
        YGO_MONSTERS.put(96851799L, HINOTAMA_SOUL);
        YGO_MONSTERS.put(85639257L, AQUA_MADOOR);
        YGO_MONSTERS.put(15401633L, KAGEMUSHA_OF_THE_BLUE_FLAME);
        YGO_MONSTERS.put(58528964L, FLAME_GHOST);
        YGO_MONSTERS.put(57305373L, TWO_MOUTH_DARKRULER);
        YGO_MONSTERS.put(40826495L, DISSOLVEROCK);
        YGO_MONSTERS.put(39004808L, ROOT_WATER);
        YGO_MONSTERS.put(18710707L, THE_FURIOUS_SEA_KING);
        YGO_MONSTERS.put(22910685L, GREEN_PHANTOM_KING);
        YGO_MONSTERS.put(85309439L, RAY_TEMPERATURE);
        YGO_MONSTERS.put(84686841L, KING_FOG);
        YGO_MONSTERS.put(83464209L, MYSTICAL_SHEEP_2);
        YGO_MONSTERS.put(44287299L, MASAKI_THE_LEGENDARY_SWORDSMAN);
        YGO_MONSTERS.put(85705804L, KURAMA);
        YGO_MONSTERS.put(15025844L, MYSTICAL_ELF);
        YGO_MONSTERS.put(72842870L, TYHONE);
        YGO_MONSTERS.put(32452818L, BEAVER_WARRIOR);
        YGO_MONSTERS.put(28279543L, CURSE_OF_DRAGON);
        YGO_MONSTERS.put(54541900L, KARBONALA_WARRIOR);
        YGO_MONSTERS.put(13039848L, GIANT_SOLDIER_OF_STONE);
        YGO_MONSTERS.put(1784619L, URABY);
        YGO_MONSTERS.put(74677422L, RED_EYES_BLACK_DRAGON);
        YGO_MONSTERS.put(33066139L, REAPER_OF_THE_CARDS);
        YGO_MONSTERS.put(36304921L, WITTY_PHANTOM);
        YGO_MONSTERS.put(94675535L, LARVAS);
        YGO_MONSTERS.put(20060230L, HARD_ARMOR);
        YGO_MONSTERS.put(93553943L, MAN_EATER);
        YGO_MONSTERS.put(56342351L, M_WARRIOR_1);
        YGO_MONSTERS.put(92731455L, M_WARRIOR_2);
        YGO_MONSTERS.put(80770678L, SPIRIT_OF_THE_HARP);
        YGO_MONSTERS.put(53153481L, ARMAILL);
        YGO_MONSTERS.put(63308047L, TERRA_THE_TERRIBLE);

        YGO_MONSTERS.put(16768387L, BIG_EYE);

        YGO_MONSTERS.put(69123138L, ZERA_THE_MANT);

        ENTITY_TYPES.register(eventBus);
    }
}
