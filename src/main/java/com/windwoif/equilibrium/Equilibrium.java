package com.windwoif.equilibrium;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.windwoif.equilibrium.content.reactors.connection.ReactorConnectionManager;
import com.windwoif.equilibrium.content.recipe.chemical.chemicals.Chemicals;
import com.windwoif.equilibrium.content.recipe.chemical.structure.Structure;
import com.windwoif.equilibrium.content.recipe.chemical.structure.ionicCompund.SaltThermo;
import com.windwoif.equilibrium.content.recipe.material.Materials;
import com.windwoif.equilibrium.content.recipe.reaction.Reactions;
import com.windwoif.equilibrium.network.EquilibriumNetwork;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.slf4j.Logger;


// The value here should match an entry in the META-INF/mods.toml file
@Mod(Equilibrium.MODID)
public class Equilibrium
{
    public static final String MODID = "equilibrium";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Equilibrium.MODID);

    public static ResourceLocation modLoc(String path){
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID);

    private static void initializeRegistries() {
        AllBlocks.init();
        AllItems.init();
        AllEntityTypes.init();
        AllBlockEntityTypes.init();
        AllRecipeSerializers.init();

        SaltThermo.load();
        Structure.init();
        Chemicals.init();
        Reactions.init();

    }
    public Equilibrium(FMLJavaModLoadingContext context) {
        initializeRegistries();
        IEventBus modEventBus = context.getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        REGISTRATE.registerEventListeners(modEventBus);

        AllCreativeModeTabs.register(modEventBus);

        ENTITY_TYPES.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);



//        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        EquilibriumNetwork.registerPackets();
//        com.windwoif.balance.dimension.DimensionAtmosphere.init();
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        Materials.init();
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
//        // Do something when the server starts
//        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            // Some client setup code
//            LOGGER.info("HELLO FROM CLIENT SETUP");
//            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }

    @Mod.EventBusSubscriber(modid = Equilibrium.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ServerEvents {
        @SubscribeEvent
        public static void onServerTick(TickEvent.ServerTickEvent event) {
            if (event.phase == TickEvent.Phase.END) {
                MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
                if (server == null) {
                    return;
                }
                for (ServerLevel level : server.getAllLevels()) {
                    ReactorConnectionManager manager = ReactorConnectionManager.get(level);
                    if (manager != null) {
                        manager.tick();
                    }
                }
            }
        }
    }

}
