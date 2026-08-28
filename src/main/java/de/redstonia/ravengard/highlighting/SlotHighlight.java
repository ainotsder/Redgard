package de.redstonia.ravengard.highlighting;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.awt.*;

public record SlotHighlight(int slotId, Color color) {
    public void doHighlight(GuiGraphicsExtractor graphics, AbstractContainerMenu menu) {
        var slot = menu.getSlot(slotId);
        int x = slot.x;
        int y = slot.y;
        int rgb = color.getRGB();

        graphics.horizontalLine(x, x+16, y, rgb);
        graphics.horizontalLine(x, x+16, y+16, rgb);

        graphics.verticalLine(x, y, y+16, rgb);
        graphics.verticalLine(x+16, y, y+16, rgb);
    }
}
