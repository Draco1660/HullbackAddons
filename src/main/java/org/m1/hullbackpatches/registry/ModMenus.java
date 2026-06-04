package org.m1.hullbackpatches.registry;

import org.m1.hullbackpatches.Hullbackpatches;
import org.m1.hullbackpatches.menu.HullbackChestMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, Hullbackpatches.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<HullbackChestMenu>> HULLBACK_CHEST =
            MENUS.register("hullback_chest", () -> IMenuTypeExtension.create(HullbackChestMenu::fromNetwork));
}
