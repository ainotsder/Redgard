package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemProtection;

import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class ProtectedItemHighlighter implements SlotHighlighter {
    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if (!CONFIG.enableCrownValueHighlighter)
            return;
        var protectedSlots = menu.slots().stream()
                .filter(slot ->
                        slot.isPlayerInv() && ItemProtection.isItemProtected(slot.item()) && !slot.item().isDummy())
                .toList();
        for(var slot : protectedSlots)
            highlights.add(new SlotHighlight(slot.slotId(), CONFIG.protectedItemColor));
    }
}
