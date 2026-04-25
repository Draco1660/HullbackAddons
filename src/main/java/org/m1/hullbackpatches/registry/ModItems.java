package org.m1.hullbackpatches.registry;

import org.m1.hullbackpatches.Hullbackpatches;
import org.m1.hullbackpatches.item.HullbackChestItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Hullbackpatches.MODID);

    public static final RegistryObject<Item> HULLBACK_CHEST_ITEM =
            ITEMS.register("hullback_chest", () -> new HullbackChestItem(new Item.Properties().stacksTo(1)));
}