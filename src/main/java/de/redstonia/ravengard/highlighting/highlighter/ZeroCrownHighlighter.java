package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;

import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class ZeroCrownHighlighter implements SlotHighlighter {
    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if (!CONFIG.enableCrownValueHighlighter)
            return;
        var highlightedIds = getAlreadyHighlightedSlotIds(highlights);
        var zeroCrownSlots = menu.slots().stream()
                .filter(slot ->
                        slot.isPlayerInv() && !slot.item().isDummy() && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() <= 0)
                .toList();
        for(var slot : zeroCrownSlots)
            highlights.add(new SlotHighlight(slot.slotId(), CONFIG.zeroCrownsColor));
    }
}
