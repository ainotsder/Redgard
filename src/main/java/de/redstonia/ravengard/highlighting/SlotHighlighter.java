package de.redstonia.ravengard.highlighting;

import de.redstonia.ravengard.inventory.RavengardContainerMenu;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


public interface SlotHighlighter {
    void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights);

    default Set<Integer> getAlreadyHighlightedSlotIds(List<SlotHighlight> highlights) {
        final Set<Integer> alreadyHighlighted = new HashSet<>(highlights.size());
        highlights.forEach(highlighted -> alreadyHighlighted.add(highlighted.slotId()));
        return alreadyHighlighted;
    }
}
