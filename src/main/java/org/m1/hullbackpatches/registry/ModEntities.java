package org.m1.hullbackpatches.registry;

import org.m1.hullbackpatches.Hullbackpatches;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, Hullbackpatches.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<HullbackChestEntity>> HULLBACK_CHEST =
            ENTITY_TYPES.register("hullback_chest", () ->
                    EntityType.Builder.of(HullbackChestEntity::new, MobCategory.MISC)
                            .sized(0.9F, 0.9F)
                            .clientTrackingRange(8)
                            .updateInterval(20)
                            .build(ResourceLocation.fromNamespaceAndPath(Hullbackpatches.MODID, "hullback_chest").toString()));
}
