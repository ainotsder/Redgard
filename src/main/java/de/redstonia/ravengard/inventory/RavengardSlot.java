package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import static de.redstonia.ravengard.Redgard.CLIENT;
import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public record RavengardSlot(RavengardContainerMenu menu, int slotId, RavengardItem item) {
    public static final RavengardSlot EMPTY = new RavengardSlot(null, NOT_FOUND_INDEX, RavengardItem.getOfOrDummy(ItemStack.EMPTY));

    public boolean isPlayerInventory() {
        Slot slot = getAsMcSlot();
        if (slot == null || CLIENT.player == null)
            return false;
        return CLIENT.player.getInventory().equals(slot.container);
    }

    public boolean isEmpty() {
        return this.equals(EMPTY);
    }

    public Slot getAsMcSlot() {
        return menu.getMcSlot(slotId);
    }

    public int getLocalSlotId() {
        Slot slot = getAsMcSlot();
        if (slot == null)
            return NOT_FOUND_INDEX;
        return slot.getContainerSlot();
    }
}
