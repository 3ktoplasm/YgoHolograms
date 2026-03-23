package com.ektoplasm.ygoholograms.entity;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.entity.custom.MonsterHologramEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;

import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class ModEntityTypes {
    public static final float DEFAULT_MONSTER_WIDTH = 1.5f;
    public static final float DEFAULT_MONSTER_HEIGHT = 6.0f;
    public static final float DEFAULT_CARD_WIDTH = 1.5f;
    public static final float DEFAULT_CARD_HEIGHT = 0.2f;
    public static final float DEFAULT_VERTICAL_CARD_WIDTH = 1.5f;
    public static final float DEFAULT_VERTICAL_CARD_HEIGHT = 3.0f;

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, YGOHolograms.MOD_ID);

//    public static RegistryObject<EntityType<MonsterHologramEntity>> newMonster(String name) {
//        return ENTITY_TYPES.register(name,
//                () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MONSTER)
//                        .sized(DEFAULT_MONSTER_WIDTH, DEFAULT_MONSTER_HEIGHT)
//                        .build(fromNamespaceAndPath(YGOHolograms.MOD_ID, name).toString()));
//    }

    // MONSTERS
//    public static String[] monsterNames =
//            {
//                    // LOB
//                    "tri_horned_dragon", "blue_eyes_white_dragon", "hitotsu_me_giant", "flame_swordsman", "skull_servant",
//                    "dark_magician", "gaia_the_fierce_knight", "celtic_guardian", "basic_insect", "mammoth_graveyard",
//                    "silver_fang", "dark_gray", "trial_of_nightmare", "nemuriko", "the_13th_grave",
//                    "charubin_the_fire_knight", "flame_manipulator", "monster_egg", "firegrass", "darkfire_dragon",
//                    "dark_king_of_the_abyss", "fiend_reflection__2", "fusionist", "turtle_tiger", "petit_dragon",
//                    "petit_angel", "hinotama_soul", "aqua_madoor", "kagemusha_of_the_blue_flame", "flame_ghost",
//                    "two_mouth_darkruler", "dissolverock", "root_water", "the_furious_sea_king", "green_phantom_king",
//                    "ray___temperature", "king_fog", "mystical_sheep__2", "masaki_the_legendary_swordsman", "kurama",
//                    "mystical_elf", "tyhone", "beaver_warrior", "curse_of_dragon", "karbonala_warrior",
//                    "giant_soldier_of_stone", "uraby", "red_eyes_black_dragon", "reaper_of_the_cards", "witty_phantom",
//                    "larvas", "hard_armor", "man_eater", "m_warrior__1", "m_warrior__2",
//                    "spirit_of_the_harp", "armaill", "terra_the_terrible", "frenzied_panda", "kumootoko",
//                    "meda_bat", "enchanting_mermaid", "fireyarou", "dragoness_the_wicked_knight", "one_eyed_shield_dragon",
//                    "metal_dragon", "spike_seadra", "tripwire_beast", "skull_red_bird", "armed_ninja",
//                    "flower_wolf", "man_eater_bug", "sand_stone", "hane_hane", "misairuzame",
//                    "steel_ogre_grotto__1", "lesser_dragon", "darkworld_thorns", "drooling_lizard", "armored_starfish",
//                    "succubus_knight", "right_leg_of_the_forbidden_one", "left_leg_of_the_forbidden_one", "right_arm_of_the_forbidden_one",
//                    "left_arm_of_the_forbidden_one", "exodia_the_forbidden_one", "gaia_the_dragon_champion",
//                    // MRD
//                    "gate_guardian", "feral_imp", "winged_dragon__guardian_of_the_fortress__1", "summoned_skull", "rock_ogre_grotto__1",
//                    "armored_lizard", "killer_needle", "larvae_moth", "harpie_lady", "harpie_lady_sisters",
//                    "kojikocy", "cocoon_of_evolution", "crawling_dragon", "armored_zombie", "mask_of_darkness",
//                    "doma_the_angel_of_silence", "white_magical_hat", "big_eye", "black_skull_dragon", "masked_sorcerer",
//                    "roaring_ocean_snake", "water_omotics", "ground_attacker_bugroth", "petit_moth", "sanga_of_the_thunder",
//                    "kazejin", "suijin", "mystic_lamp", "steel_scorpion", "ocubeam",
//                    "leghul", "ooguchi", "leogun", "blast_juggler", "jinzo__7",
//                    "magician_of_faith", "ancient_elf", "deepsea_shark", "bottom_dweller", "destroyer_golem",
//                    "kaminari_attack", "rainbow_flower", "morinphen", "mega_thunderball", "tongyo",
//                    "empress_judge", "pale_beast", "electric_lizard", "hunter_spider", "ancient_lizard_warrior",
//                    "queen_s_double", "trent", "disk_magician", "hyosube", "hibikime",
//                    "baby_dragon", "blackland_fire_dragon", "swamp_battleguard", "battle_steer", "time_wizard",
////                    "saggi_the_dark_clown",
//                    "dragon_piper",
////                    "illusionist_faceless_mage",
//                    "sangan", "great_moth",
//                    "kuriboh",
////                    "jellyfish", "castle_of_dark_illusions", "king_of_yamimakai",
//                    "catapult_turtle",
//                    "mystic_horseman", "rabid_horseman",
////                    "crass_clown", "pumpking_the_king_of_ghosts", "dream_clown",
////                    "tainted_wisdom", "ancient_brain", "guardian_of_the_labyrinth", "prevent_rat", "the_little_swordsman_of_aile",
//                    "princess_of_tsurugi", "protector_of_the_throne",
////                    "jirai_gumo",
//                    "shadow_ghoul", "labyrinth_tank",
//                    "ryu_kishin_powered",
////                    "bickuribox",
//                    "giltia_the_d__knight",
////                    "launcher_spider",
//                    "giga_tech_wolf",
//                    "thunder_dragon",
////                    "7_colored_fish",
//                    "the_immortal_of_thunder", "punished_eagle",
////                    "insect_soldiers_of_the_sky",
//                    "hoshiningen", "musician_king",
////                    "yado_karu",
//                    "cyber_saurus", "cannon_soldier",
//                    "muka_muka",
////                    "the_bistro_butcher",
//                    "star_boy", "milus_radiant", "flame_cerebrus",
//                    "niwatori", "dark_elf", "mushroom_man__2", "lava_battleguard", "witch_of_the_black_forest",
//                    "little_chimera", "bladefly", "lady_of_faith", "twin_headed_thunder_dragon",
////                    "witch_s_apprentice",
//                    "blue_winged_crown",
////                    "skull_knight", "gazelle_the_king_of_mythical_beasts", "garnecia_elefantis",
//                    "barrel_dragon",
//                    "the_unhappy_maiden", "thousand_dragon",
//                    // Vol.1
//                    "archfiend_marmot_of_nefariousness", "archfiend_mirror", "candle_of_fate", "curtain_of_the_dark_ones", "eyearmor",
//                    "fiend_s_hand", "fire_reaper", "haniwa", "hitodenchak", "hourglass_of_life",
//                    "lala_li_oon", "meotoko", "the_drdek", "thunder_kid", "tomozaurus",
//                    "winged_cleaver"
//            };


//    public static Map<String, RegistryObject<EntityType<MonsterHologramEntity>>> YGO_MONSTERS = new HashMap<>();

    public static RegistryObject<EntityType<CardHologramEntity>> YGO_CARD =
            ENTITY_TYPES.register("ygo_card",
                    () -> EntityType.Builder.of((EntityType<CardHologramEntity> pEntityType, Level pLevel) ->
                                    new CardHologramEntity(pEntityType, pLevel), MobCategory.MISC)
                            .sized(DEFAULT_CARD_WIDTH, DEFAULT_CARD_HEIGHT)
                            .build(fromNamespaceAndPath(YGOHolograms.MOD_ID, "ygo_card").toString()));

    public static RegistryObject<EntityType<CardHologramEntity>> YGO_CARD_VERTICAL =
            ENTITY_TYPES.register("ygo_card_vertical",
                    () -> EntityType.Builder.of((EntityType<CardHologramEntity> pEntityType, Level pLevel) ->
                                    new CardHologramEntity(pEntityType, pLevel, true), MobCategory.MISC)
                            .sized(DEFAULT_VERTICAL_CARD_WIDTH, DEFAULT_VERTICAL_CARD_HEIGHT)
                            .build(fromNamespaceAndPath(YGOHolograms.MOD_ID, "ygo_card_vertical").toString()));

    public static RegistryObject<EntityType<MonsterHologramEntity>> YGO_MONSTER =
            ENTITY_TYPES.register("ygo_monster",
                () -> EntityType.Builder.of(MonsterHologramEntity::new, MobCategory.MONSTER)
                .sized(DEFAULT_MONSTER_WIDTH, DEFAULT_MONSTER_HEIGHT)
                            .build(fromNamespaceAndPath(YGOHolograms.MOD_ID, "ygo_monster").toString()));

    public static void register(IEventBus eventBus) {
//        for (String name : monsterNames) {
//            YGO_MONSTERS.put(name, newMonster(name));
//        }

        ENTITY_TYPES.register(eventBus);
    }
}
