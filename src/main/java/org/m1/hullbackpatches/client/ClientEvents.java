package org.m1.hullbackpatches.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.m1.hullbackpatches.Hullbackpatches;
import org.m1.hullbackpatches.client.renderer.HullbackChestRenderer;
import org.m1.hullbackpatches.client.screen.HullbackChestScreen;
import org.m1.hullbackpatches.registry.ModEntities;
import org.m1.hullbackpatches.registry.ModMenus;

@EventBusSubscriber(modid = Hullbackpatches.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.HULLBACK_CHEST.get(), HullbackChestRenderer::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.HULLBACK_CHEST.get(), HullbackChestScreen::new);
    }
}
