package org.m1.hullbackpatches.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.m1.hullbackpatches.Hullbackpatches;
import org.m1.hullbackpatches.client.renderer.HullbackChestRenderer;
import org.m1.hullbackpatches.registry.ModEntities;

@Mod.EventBusSubscriber(modid = Hullbackpatches.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.HULLBACK_CHEST.get(), HullbackChestRenderer::new);
    }
}