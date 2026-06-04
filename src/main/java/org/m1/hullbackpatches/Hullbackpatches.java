package org.m1.hullbackpatches;

import com.fruityspikes.whaleborne.server.registries.WBCreativeTabsRegistry;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.m1.hullbackpatches.registry.ModEntities;
import org.m1.hullbackpatches.registry.ModItems;
import org.m1.hullbackpatches.registry.ModMenus;
import org.slf4j.Logger;

@Mod(Hullbackpatches.MODID)
public class Hullbackpatches {
    public static final String MODID = "hullbackpatches";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Hullbackpatches(IEventBus modEventBus) {
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addToExistingTabs);

        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("HullbackPatches common setup");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HullbackPatches server starting");
    }

    private void addToExistingTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == WBCreativeTabsRegistry.WHALEBORNE.getKey()) {
            event.accept(ModItems.HULLBACK_CHEST_ITEM.get());
        }
    }
}
