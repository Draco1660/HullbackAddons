package org.m1.hullbackpatches.item;

import com.fruityspikes.whaleborne.server.items.WhaleEquipment;
import org.m1.hullbackpatches.registry.ModEntities;
import net.minecraft.sounds.SoundEvents;

public class HullbackChestItem extends WhaleEquipment {
    public HullbackChestItem(Properties properties) {
        super(ModEntities.HULLBACK_CHEST::get, SoundEvents.CHEST_OPEN, properties);
    }
}