package com.ektoplasm.ygoholograms;

import com.ektoplasm.ygoholograms.block.ModBlocks;
import com.ektoplasm.ygoholograms.block.entity.HologramProjectorRenderer;
import com.ektoplasm.ygoholograms.block.entity.ModBlockEntities;
import com.ektoplasm.ygoholograms.clientutil.LocalResourceFiles;
import com.ektoplasm.ygoholograms.clientutil.RuntimePackSource;
import com.ektoplasm.ygoholograms.entity.ModEntityTypes;
import com.ektoplasm.ygoholograms.entity.client.CardHologramRenderer;
import com.ektoplasm.ygoholograms.entity.client.MonsterHologramRenderer;
import com.ektoplasm.ygoholograms.entity.custom.CardHologramEntity;
import com.ektoplasm.ygoholograms.item.ModItems;
import com.ektoplasm.ygoholograms.network.HologramProjectorMessages;
import com.ektoplasm.ygoholograms.screen.HologramProjectorScreen;
import com.ektoplasm.ygoholograms.screen.ModMenuTypes;
import com.mojang.logging.LogUtils;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.clientutil.CardRenderUtil;
import de.cas_ual_ty.ydm.duel.DuelContainer;
import de.cas_ual_ty.ydm.duel.screen.DuelContainerScreen;
import de.cas_ual_ty.ydm.duel.screen.DuelScreenBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.TickEvent;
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
import software.bernie.geckolib3.resource.GeckoLibCache;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(YGOHolograms.MOD_ID)
public class YGOHolograms
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "ygoholograms";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();
    public static SimpleChannel channel;

    public static boolean isLookingAtCard = false;
    public static CardHolder holderLookedAt = CardHolder.DUMMY;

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

    public static void log(String s)
    {
        LOGGER.info("[" + MOD_ID + "] " + s);
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientTickHandler {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            Minecraft mc = Minecraft.getInstance();
            if (event.phase != TickEvent.Phase.END || mc.player == null || mc.level == null) {
                return;
            }

            // Check if the player is looking at a card hologram and retrieve the one they're the most likely looking at
            AABB box = mc.player.getBoundingBox().inflate(40.0D);
            List<CardHologramEntity> cardEntities = mc.level.getEntitiesOfClass(CardHologramEntity.class, box);
            double maxLook = 1.0D;
            for (CardHologramEntity cardEntity : cardEntities) {
                double look = cardEntity.isLookingAtMe(mc.player);
                if (look > maxLook) {
                    maxLook = look;
                    holderLookedAt = cardEntity.getHolder();
                }
            }
            isLookingAtCard = maxLook > 1.0D;

//            YGOHolograms.log("=========== RESOURCE MANAGER ===============");
//            Minecraft.getInstance()
//                    .getResourceManager()
//                    .listResources("geo", rl -> true)
//                    .forEach((rl, res) -> System.out.println("FOUND: " + rl));
//            YGOHolograms.log("=========== GECKOLIB ===============");
//            GeckoLibCache.getInstance().getGeoModels().keySet().forEach(rl -> System.out.println("FOUND: " + rl));
        }

        @SubscribeEvent
        public static void onRenderGameOverlay(RenderGuiOverlayEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            if (event.getOverlay() == VanillaGuiOverlay.HOTBAR.type() && mc.player != null && mc.level != null) {
                return;
            }

            // If the player is looking at a card, display its information
            if (isLookingAtCard) {
                CardRenderUtil.renderCardInfo(event.getPoseStack(), holderLookedAt);
            }
        }
    }

    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
    public class RuntimePackRegistration {

        @SubscribeEvent
        public static void addPackFinders(AddPackFindersEvent event) {
            if (event.getPackType() != PackType.CLIENT_RESOURCES) return;

//            RepositorySource source = new YGOHResourcePackFinder();
//            event.addRepositorySource(source);

            Path runtimePath = Paths.get("ygoh_resources");
            event.addRepositorySource(new RuntimePackSource(runtimePath));
        }
    }


    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
//            event.enqueueWork(LocalResourceFiles::initFolders);
            event.enqueueWork(LocalResourceFiles::init);
//            event.enqueueWork(CardTextures::init);
//            event.enqueueWork(YGOHResourcePackLoader::register);


//            for (String name : monsterNames) {
//                EntityRenderers.register(ModEntityTypes.YGO_MONSTERS.get(name).get(),
//                        renderManager -> new MonsterHologramRenderer(name, renderManager));
//            }
            BlockEntityRenderers.register(ModBlockEntities.HOLOGRAM_PROJECTOR.get(), HologramProjectorRenderer::new);

            EntityRenderers.register(ModEntityTypes.YGO_MONSTER.get(), MonsterHologramRenderer::new);

            EntityRenderers.register(ModEntityTypes.YGO_CARD.get(),
                    renderManager -> new CardHologramRenderer( false, renderManager));
            EntityRenderers.register(ModEntityTypes.YGO_CARD_VERTICAL.get(),
                    renderManager -> new CardHologramRenderer(true, renderManager));

//            for (int i = 0 ; i < ModEntityTypes.cardNames.length; i++) {
//                String name = ModEntityTypes.cardNames[i];
//                EntityRenderers.register(ModEntityTypes.YGO_CARDS.get(name).get(),
//                        renderManager -> new CardHologramRenderer(name, false, renderManager));
//            }

//            for (int i = 0 ; i < ModEntityTypes.cardNames.length; i++) {
//                String name = ModEntityTypes.cardNames[i];
//                EntityRenderers.register(ModEntityTypes.YGO_CARDS_VERTICAL.get(name).get(),
//                        renderManager -> new CardHologramRenderer(name, true, renderManager));
//            }

            MenuScreens.register(ModMenuTypes.HOLOGRAM_PROJECTOR_MENU.get(), HologramProjectorScreen::new);
            MenuScreens.<DuelContainer, DuelContainerScreen<DuelContainer>>register(ModMenuTypes.HOLO_DUEL_BLOCK_CONTAINER.get(), DuelScreenBase::new);
        }
    }
}
