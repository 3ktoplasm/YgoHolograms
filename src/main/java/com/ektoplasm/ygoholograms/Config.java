package com.ektoplasm.ygoholograms;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = YGOHolograms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.ConfigValue<Boolean> USE_SPEC_CARD_TEXTURES = BUILDER
            .comment("Whether individual textures are generated for each card and used by card holograms instead of the default textures with no artwork")
            .define("useSpecCardTextures", false);

    public static final ForgeConfigSpec.ConfigValue<Boolean> USE_MONSTER_MODELS = BUILDER
            .comment("Whether models for monster holograms are downloaded from the specified database and used. Warning: this makes one Github API call at launch time (limited to 60/hour)")
            .define("useMonsterModels", false);

    public static final ForgeConfigSpec.ConfigValue<String> MODELS_DB_REPO = BUILDER
            .comment("Name of the github repo (in the form OWNER/REPO) containing models for monster holograms")
            .define("modelsDbRepo", "3ktoplasm/YGO-MC-Models");

    public static final ForgeConfigSpec.ConfigValue<String> MODELS_DB_BRANCH = BUILDER
            .comment("Branch of the github repo containing models for monster holograms (generally main or master)")
            .define("modelsDbBranch", "main");

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static Boolean useSpecCardTextures;
    public static Boolean useMonsterModels;
    public static String modelsDbRepo;
    public static String modelsDbBranch;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        useSpecCardTextures = USE_SPEC_CARD_TEXTURES.get();
        useMonsterModels = USE_MONSTER_MODELS.get();
        modelsDbRepo = MODELS_DB_REPO.get();
        modelsDbBranch = MODELS_DB_BRANCH.get();
    }
}
