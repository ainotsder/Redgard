package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.world.inventory.Slot;

import static de.redstonia.ravengard.Redgard.CLIENT;

public record RavengardSlot(RavengardContainerMenu menu, int slotId, RavengardItem item) {

    public int getLocalSlotId() {
        return getAsMcSlot().getContainerSlot();
    }

    public boolean isPlayerInventory() {
        assert CLIENT.player != null;
        return CLIENT.player.getInventory().equals(getAsMcSlot().container);
    }

    public Slot getAsMcSlot() {
        return menu.getMcSlot(slotId);
    }
}
