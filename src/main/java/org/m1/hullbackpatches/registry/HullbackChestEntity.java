package org.m1.hullbackpatches.registry;

import com.fruityspikes.whaleborne.server.entities.HullbackEntity;
import org.jetbrains.annotations.NotNull;
import org.m1.hullbackpatches.menu.HullbackChestMenu;
import com.fruityspikes.whaleborne.server.entities.WhaleWidgetEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HasCustomInventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkHooks;
import net.minecraft.world.SimpleContainer;

public class HullbackChestEntity extends WhaleWidgetEntity implements HasCustomInventoryScreen, MenuProvider {
    public final SimpleContainer inventory = new SimpleContainer(27);

    public HullbackChestEntity(EntityType<?> entityType, Level level) {
        super(entityType, level, ModItems.HULLBACK_CHEST_ITEM.get());
    }

    @Override
    public @NotNull InteractionResult interact(Player player, InteractionHand hand) {
        if (!this.level().isClientSide) {
            openCustomInventoryScreen(player);
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide);
    }

    @Override
    public void openCustomInventoryScreen(@NotNull Player player) {
        if (!this.level().isClientSide && player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, this, buf -> buf.writeInt(this.getId()));
        }
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.translatable("menu.title.hullbackpatches.hullback_chest");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, @NotNull Inventory playerInventory, @NotNull Player player) {
        return new HullbackChestMenu(containerId, playerInventory, this.inventory);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);

        ListTag items = new ListTag();
        for (int i = 0; i < this.inventory.getContainerSize(); i++) {
            ItemStack stack = this.inventory.getItem(i);
            if (!stack.isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putByte("Slot", (byte) i);
                stack.save(itemTag);
                items.add(itemTag);
            }
        }
        tag.put("Items", items);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);

        ListTag items = tag.getList("Items", 10);
        for (int i = 0; i < items.size(); i++) {
            CompoundTag itemTag = items.getCompound(i);
            int slot = itemTag.getByte("Slot") & 255;
            if (slot < this.inventory.getContainerSize()) {
                this.inventory.setItem(slot, ItemStack.of(itemTag));
            }
        }
    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        if (!this.level().isClientSide) {
            if (this.getVehicle() instanceof HullbackEntity hullback) {
                int seat = hullback.getSeatByEntity(this); // ✅ ask the hullback directly
                if (seat != -1) {
                    hullback.assignSeat(seat, null); // clear by UUID
                }
            }
            if (reason.shouldDestroy()) {
                Containers.dropContents(this.level(), this.blockPosition(), this.inventory);
            }
        }
        super.remove(reason);
    }
}
