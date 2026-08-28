package de.redstonia.ravengard.highlighting;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.awt.*;

public record SlotHighlight(int slotId, Color color) {
    public void doHighlight(GuiGraphicsExtractor graphics, AbstractContainerMenu menu) {
        var slot = menu.getSlot(slotId);
        int x = slot.x;
        int y = slot.y;
        graphics.fill(x, y, x + 16, y + 16, color.getRGB());
    }
}
