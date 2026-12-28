package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemProtection;

import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class ProtectedItemHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(List<SlotHighlight> highlights) {
        if (!CONFIG.enableCrownValueHighlighter)
            return;
        var menu = RavengardContainerMenu.getContainerMenu();
        var protectedSlots = menu.slots().stream()
                .filter(slot ->
                        ItemProtection.isItemProtected(slot.item()) && !slot.item().isDummy())
                .toList();
        for (var slot : protectedSlots)
            highlights.add(new SlotHighlight(slot.slotId(), CONFIG.protectedItemColor));
    }
}
