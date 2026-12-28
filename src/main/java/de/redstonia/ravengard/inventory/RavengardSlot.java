package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.world.item.ItemStack;

import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public record RavengardSlot(int slotId, RavengardItem item) {
    public static final RavengardSlot EMPTY = new RavengardSlot(NOT_FOUND_INDEX, RavengardItem.getOfOrDummy(ItemStack.EMPTY));

    public boolean isEmpty() {
        return this.equals(EMPTY);
    }
}
