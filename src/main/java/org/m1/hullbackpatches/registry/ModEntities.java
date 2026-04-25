package org.m1.hullbackpatches.registry;
import org.m1.hullbackpatches.Hullbackpatches;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Hullbackpatches.MODID);

    public static final RegistryObject<EntityType<HullbackChestEntity>> HULLBACK_CHEST =
            ENTITY_TYPES.register("hullback_chest", () ->
                    EntityType.Builder.of(HullbackChestEntity::new, MobCategory.MISC)
                            .sized(0.9F, 0.9F)
                            .clientTrackingRange(8)
                            .updateInterval(20)
                            .build(Hullbackpatches.MODID + ":hullback_chest"));
}