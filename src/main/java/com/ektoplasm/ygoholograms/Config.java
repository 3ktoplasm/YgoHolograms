package com.ektoplasm.ygoholograms;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = YgoHolograms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.ConfigValue<String> MODELS_DB_SOURCE_URL = BUILDER
            .comment("Link to the .json file of the database of models for monster holograms")
            .define("modelsDbSourceUrl", "https://raw.githubusercontent.com/3ktoplasm/YH-Models/main/models_db.json");

    public static final ForgeConfigSpec.ConfigValue<Boolean> USE_MONSTER_MODELS = BUILDER
            .comment("Whether models for monster holograms are downloaded from the specified database and used.")
            .define("useMonsterModels", true);

    public static final ForgeConfigSpec.ConfigValue<Boolean> USE_SPEC_CARD_TEXTURES = BUILDER
            .comment("Whether individual textures are generated for each card and used by card holograms instead of the default textures with no artwork")
            .define("useSpecCardTextures", true);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static Boolean useSpecCardTextures;
    public static Boolean useMonsterModels;
    public static String modelsDbSourceUrl;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        useSpecCardTextures = USE_SPEC_CARD_TEXTURES.get();
        useMonsterModels = USE_MONSTER_MODELS.get();
        modelsDbSourceUrl = MODELS_DB_SOURCE_URL.get();
    }
}
