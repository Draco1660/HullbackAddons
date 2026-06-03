package org.m1.hullbackpatches.registry;

import org.m1.hullbackpatches.Hullbackpatches;
import org.m1.hullbackpatches.item.HullbackChestItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, Hullbackpatches.MODID);

    public static final DeferredHolder<Item, Item> HULLBACK_CHEST_ITEM =
            ITEMS.register("hullback_chest", () -> new HullbackChestItem(new Item.Properties().stacksTo(1)));
}
