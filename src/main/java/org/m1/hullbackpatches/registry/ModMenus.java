package org.m1.hullbackpatches.registry;

import org.m1.hullbackpatches.Hullbackpatches;
import org.m1.hullbackpatches.menu.HullbackChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, Hullbackpatches.MODID);

    public static final RegistryObject<MenuType<HullbackChestMenu>> HULLBACK_CHEST =
            MENUS.register("hullback_chest", () -> IForgeMenuType.create(HullbackChestMenu::fromNetwork));
}