package com.ektoplasm.ygoholograms;

import com.ektoplasm.ygoholograms.block.ModBlocks;
import com.ektoplasm.ygoholograms.block.entity.ModBlockEntities;
import com.ektoplasm.ygoholograms.entity.ModEntityTypes;
import com.ektoplasm.ygoholograms.entity.client.card.*;
import com.ektoplasm.ygoholograms.entity.client.monster.*;
import com.ektoplasm.ygoholograms.item.custom.ModItems;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
import com.ektoplasm.ygoholograms.screen.HologramProjectorScreen;
import com.ektoplasm.ygoholograms.screen.ModMenuTypes;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import org.slf4j.Logger;
import software.bernie.geckolib3.GeckoLib;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(YGOHolograms.MODID)
public class YGOHolograms
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "ygoholograms";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
    public static SimpleChannel channel;

    public YGOHolograms(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModEntityTypes.register(modEventBus);
        ModBlockEntities.register(modEventBus);

        GeckoLib.initialize();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // Networking initialisation
        channel = NetworkRegistry.newSimpleChannel(ResourceLocation.fromNamespaceAndPath("ygoholograms", "main"),
                () -> "1", "1"::equals, "1"::equals);
        channel.registerMessage(0, HologramProjectorMessages.ChangeBattlePosition.class,
                HologramProjectorMessages.ChangeBattlePosition::encode,
                HologramProjectorMessages.ChangeBattlePosition::decode,
                HologramProjectorMessages.ChangeBattlePosition::handle);
//        Config.items.forEach((item) -> LOGGER.info("ITEM >> {}", item.toString()));
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());

            EntityRenderers.register(ModEntityTypes.TRI_HORNED_DRAGON.get(), TriHornedDragonRenderer::new);
            EntityRenderers.register(ModEntityTypes.BLUE_EYES_WHITE_DRAGON.get(), BlueEyesWhiteDragonRenderer::new);
            EntityRenderers.register(ModEntityTypes.HITOTSU_ME_GIANT.get(), HitotsuMeGiantRenderer::new);
            EntityRenderers.register(ModEntityTypes.FLAME_SWORDSMAN.get(), FlameSwordsmanRenderer::new);
            EntityRenderers.register(ModEntityTypes.SKULL_SERVANT.get(), SkullServantRenderer::new);
            EntityRenderers.register(ModEntityTypes.DARK_MAGICIAN.get(), DarkMagicianRenderer::new);
            EntityRenderers.register(ModEntityTypes.GAIA_THE_FIERCE_KNIGHT.get(), GaiaTheFierceKnightRenderer::new);
            EntityRenderers.register(ModEntityTypes.CELTIC_GUARDIAN.get(), CelticGuardianRenderer::new);
            EntityRenderers.register(ModEntityTypes.BASIC_INSECT.get(), BasicInsectRenderer::new);
            EntityRenderers.register(ModEntityTypes.MAMMOTH_GRAVEYARD.get(), MammothGraveyardRenderer::new);
            EntityRenderers.register(ModEntityTypes.SILVER_FANG.get(), SilverFangRenderer::new);
            EntityRenderers.register(ModEntityTypes.TRIAL_OF_NIGHTMARE.get(), TrialOfNightmareRenderer::new);
            EntityRenderers.register(ModEntityTypes.NEMURIKO.get(), NemurikoRenderer::new);
            EntityRenderers.register(ModEntityTypes.THE_13TH_GRAVE.get(), The13thGraveRenderer::new);
            EntityRenderers.register(ModEntityTypes.CHARUBIN_THE_FIRE_KNIGHT.get(), CharubinTheFireKnightRenderer::new);
            EntityRenderers.register(ModEntityTypes.FLAME_MANIPULATOR.get(), FlameManipulatorRenderer::new);
            EntityRenderers.register(ModEntityTypes.MONSTER_EGG.get(), MonsterEggRenderer::new);
            EntityRenderers.register(ModEntityTypes.FIREGRASS.get(), FiregrassRenderer::new);
            EntityRenderers.register(ModEntityTypes.DARKFIRE_DRAGON.get(), DarkfireDragonRenderer::new);
            EntityRenderers.register(ModEntityTypes.DARK_KING_OF_THE_ABYSS.get(), DarkKingOfTheAbyssRenderer::new);
            EntityRenderers.register(ModEntityTypes.FIEND_REFLECTION_2.get(), FiendReflection2Renderer::new);
            EntityRenderers.register(ModEntityTypes.FUSIONIST.get(), FusionistRenderer::new);
            EntityRenderers.register(ModEntityTypes.TURTLE_TIGER.get(), TurtleTigerRenderer::new);
            EntityRenderers.register(ModEntityTypes.PETIT_DRAGON.get(), PetitDragonRenderer::new);
            EntityRenderers.register(ModEntityTypes.PETIT_ANGEL.get(), PetitAngelRenderer::new);
            EntityRenderers.register(ModEntityTypes.HINOTAMA_SOUL.get(), HinotamaSoulRenderer::new);
            EntityRenderers.register(ModEntityTypes.AQUA_MADOOR.get(), AquaMadoorRenderer::new);
            EntityRenderers.register(ModEntityTypes.KAGEMUSHA_OF_THE_BLUE_FLAME.get(), KagemushaOfTheBlueFlameRenderer::new);
            EntityRenderers.register(ModEntityTypes.FLAME_GHOST.get(), FlameGhostRenderer::new);
            EntityRenderers.register(ModEntityTypes.TWO_MOUTH_DARKRULER.get(), TwoMouthDarkrulerRenderer::new);
            EntityRenderers.register(ModEntityTypes.DISSOLVEROCK.get(), DissolverockRenderer::new);
            EntityRenderers.register(ModEntityTypes.ROOT_WATER.get(), RootWaterRenderer::new);
            EntityRenderers.register(ModEntityTypes.THE_FURIOUS_SEA_KING.get(), TheFuriousSeaKingRenderer::new);
            EntityRenderers.register(ModEntityTypes.GREEN_PHANTOM_KING.get(), GreenPhantomKingRenderer::new);
            EntityRenderers.register(ModEntityTypes.RAY_TEMPERATURE.get(), RayTemperatureRenderer::new);
            EntityRenderers.register(ModEntityTypes.KING_FOG.get(), KingFogRenderer::new);
            EntityRenderers.register(ModEntityTypes.MYSTICAL_SHEEP_2.get(), MysticalSheep2Renderer::new);
            EntityRenderers.register(ModEntityTypes.MASAKI_THE_LEGENDARY_SWORDSMAN.get(), MasakiTheLegendarySwordsmanRenderer::new);
            EntityRenderers.register(ModEntityTypes.KURAMA.get(), KuramaRenderer::new);
            EntityRenderers.register(ModEntityTypes.MYSTICAL_ELF.get(), MysticalElfRenderer::new);
            EntityRenderers.register(ModEntityTypes.TYHONE.get(), TyhoneRenderer::new);
            EntityRenderers.register(ModEntityTypes.BEAVER_WARRIOR.get(), BeaverWarriorRenderer::new);
            EntityRenderers.register(ModEntityTypes.CURSE_OF_DRAGON.get(), CurseOfDragonRenderer::new);
            EntityRenderers.register(ModEntityTypes.KARBONALA_WARRIOR.get(), KarbonalaWarriorRenderer::new);
            EntityRenderers.register(ModEntityTypes.GIANT_SOLDIER_OF_STONE.get(), GiantSoldierOfStoneRenderer::new);
            EntityRenderers.register(ModEntityTypes.URABY.get(), UrabyRenderer::new);
            EntityRenderers.register(ModEntityTypes.RED_EYES_BLACK_DRAGON.get(), RedEyesBlackDragonRenderer::new);
            EntityRenderers.register(ModEntityTypes.REAPER_OF_THE_CARDS.get(), ReaperOfTheCardsRenderer::new);
            EntityRenderers.register(ModEntityTypes.WITTY_PHANTOM.get(), WittyPhantomRenderer::new);
            EntityRenderers.register(ModEntityTypes.LARVAS.get(), LarvasRenderer::new);
            EntityRenderers.register(ModEntityTypes.HARD_ARMOR.get(), HardArmorRenderer::new);
            EntityRenderers.register(ModEntityTypes.MAN_EATER.get(), ManEaterRenderer::new);
            EntityRenderers.register(ModEntityTypes.M_WARRIOR_1.get(), MWarrior1Renderer::new);
            EntityRenderers.register(ModEntityTypes.M_WARRIOR_2.get(), MWarrior2Renderer::new);
            EntityRenderers.register(ModEntityTypes.SPIRIT_OF_THE_HARP.get(), SpiritOfTheHarpRenderer::new);
            EntityRenderers.register(ModEntityTypes.ARMAILL.get(), ArmaillRenderer::new);
            EntityRenderers.register(ModEntityTypes.TERRA_THE_TERRIBLE.get(), TerraTheTerribleRenderer::new);

            EntityRenderers.register(ModEntityTypes.BIG_EYE.get(), BigEyeRenderer::new);

            EntityRenderers.register(ModEntityTypes.ZERA_THE_MANT.get(), ZeraTheMantRenderer::new);

            EntityRenderers.register(ModEntityTypes.NORMAL_MONSTER_CARD.get(), NormalMonsterCardRenderer::new);
            EntityRenderers.register(ModEntityTypes.EFFECT_MONSTER_CARD.get(), EffectMonsterCardRenderer::new);
            EntityRenderers.register(ModEntityTypes.FUSION_MONSTER_CARD.get(), FusionMonsterCardRenderer::new);
            EntityRenderers.register(ModEntityTypes.RITUAL_MONSTER_CARD.get(), RitualMonsterCardRenderer::new);
            EntityRenderers.register(ModEntityTypes.SPELL_CARD.get(), SpellCardRenderer::new);
            EntityRenderers.register(ModEntityTypes.TRAP_CARD.get(), TrapCardRenderer::new);
            EntityRenderers.register(ModEntityTypes.SPELL_CARD_VERTICAL.get(), SpellCardVerticalRenderer::new);
            EntityRenderers.register(ModEntityTypes.TRAP_CARD_VERTICAL.get(), TrapCardVerticalRenderer::new);
            EntityRenderers.register(ModEntityTypes.NORMAL_MONSTER_CARD_VERTICAL.get(), NormalMonsterCardVerticalRenderer::new);
            EntityRenderers.register(ModEntityTypes.CARD_BACK.get(), CardBackRenderer::new);

            MenuScreens.register(ModMenuTypes.HOLOGRAM_PROJECTOR_MENU.get(), HologramProjectorScreen::new);
        }
    }
}
