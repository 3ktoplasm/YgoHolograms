package com.ektoplasm.ygoholograms;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = YGOHolograms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.ConfigValue<String> MODELS_DB_REPO = BUILDER
            .comment("Name of the github repo (in the form OWNER/REPO) containing models for monster holograms")
            .define("modelsDbRepo", "3ktoplasm/YGOH-DB");

    public static final ForgeConfigSpec.ConfigValue<String> MODELS_DB_BRANCH = BUILDER
            .comment("Branch of the github repo containing models for monster holograms (generally main or master)")
            .define("modelsDbBranch", "main");

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static String modelsDbRepo;
    public static String modelsDbBranch;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        modelsDbRepo = MODELS_DB_REPO.get();
        modelsDbBranch = MODELS_DB_BRANCH.get();
    }
}
