package org.m1.hullbackpatches;

import com.mojang.logging.LogUtils;
import org.m1.hullbackpatches.registry.ModEntities;
import org.m1.hullbackpatches.registry.ModItems;
import org.m1.hullbackpatches.registry.ModMenus;
import org.m1.hullbackpatches.client.screen.HullbackChestScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Hullbackpatches.MODID)
public class Hullbackpatches {
    public static final String MODID = "hullbackpatches";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Hullbackpatches() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addToExistingTabs);

        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("HullbackPatches common setup");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HullbackPatches server starting");
    }

    public void addToExistingTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == com.fruityspikes.whaleborne.server.registries.WBCreativeTabsRegistry.WHALEBORNE.get()) {
            event.accept(ModItems.HULLBACK_CHEST_ITEM.get());
        }
    }
    
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> MenuScreens.register(ModMenus.HULLBACK_CHEST.get(), HullbackChestScreen::new));
        }
    }
}