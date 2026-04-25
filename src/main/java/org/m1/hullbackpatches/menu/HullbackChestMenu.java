package org.m1.hullbackpatches.menu;

import org.jetbrains.annotations.NotNull;
import org.m1.hullbackpatches.registry.HullbackChestEntity;
import org.m1.hullbackpatches.registry.ModMenus;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;

public class HullbackChestMenu extends AbstractContainerMenu {

    private static final int CHEST_ROWS = 6;
    private static final int CHEST_SIZE = CHEST_ROWS * 9;

    private final Container container;

    public HullbackChestMenu(int containerId, Inventory playerInventory, Container container) {
        super(ModMenus.HULLBACK_CHEST.get(), containerId);
        this.container = container;

        for (int row = 0; row < CHEST_ROWS; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(
                        container,
                        col + row * 9,
                        8 + col * 18,
                        18 + row * 18
                ));
            }
        }
        int playerInventoryX = 8;
        // move player inventory downward for larger chest GUI
        int playerInventoryY = 84 + (CHEST_ROWS - 3) * 18;
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(
                        playerInventory,
                        col + row * 9 + 9,
                        playerInventoryX + col * 18,
                        playerInventoryY + row * 18
                ));
            }
        }
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(
                    playerInventory,
                    col,
                    playerInventoryX + col * 18,
                    playerInventoryY + 58
            ));
        }
    }

    public static HullbackChestMenu fromNetwork(
            int containerId,
            Inventory playerInventory,
            FriendlyByteBuf buf
    ) {
        int entityId = buf.readInt();
        Entity entity = playerInventory.player.level().getEntity(entityId);

        if (entity instanceof HullbackChestEntity chestEntity) {
            return new HullbackChestMenu(
                    containerId,
                    playerInventory,
                    chestEntity.inventory
            );
        }
        return new HullbackChestMenu(
                containerId,
                playerInventory,
                new SimpleContainer(CHEST_SIZE)
        );
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return this.container.stillValid(player);
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int index) {
        ItemStack moved = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            moved = stackInSlot.copy();

            int totalSize = CHEST_SIZE + 36;

            if (index < CHEST_SIZE) {
                if (!this.moveItemStackTo(stackInSlot, CHEST_SIZE, totalSize, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(stackInSlot, 0, CHEST_SIZE, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stackInSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stackInSlot.getCount() == moved.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, stackInSlot);
        }

        return moved;
    }
}