package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemProtection;
import de.redstonia.ravengard.item.tag.ItemCategory;

import java.util.Comparator;
import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class ZeroCrownHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(List<SlotHighlight> highlights) {
        if (!CONFIG.enableCrownValueHighlighter)
            return;
        var menu = RavengardContainerMenu.getContainerMenu();
        var highlightedIds = getAlreadyHighlightedSlotIds(highlights);
        var zeroCrownSlots = menu.slots().stream()
                .filter(slot ->
                        menu.isPlayerInventory() && !ItemProtection.isItemProtected(slot.item()) && !slot.item().isDummy() && !slot.item().isOf(ItemCategory.CONSUMABLES) && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() <= 0)
                .toList();
        for (var slot : zeroCrownSlots)
            highlights.add(new SlotHighlight(slot.slotId(), CONFIG.zeroCrownsColor));
        if (!zeroCrownSlots.isEmpty() || !menu.isPlayerInventory())
            return;
        var leastValuableSlot = menu.slots().stream()
                .filter(slot ->
                        menu.isPlayerInventory() && !ItemProtection.isItemProtected(slot.item()) && !slot.item().isDummy() && !slot.item().isOf(ItemCategory.CONSUMABLES) && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() > 0)
                .min(Comparator.comparingInt(slot -> slot.item().getCrownValue()));
        if (leastValuableSlot.isPresent() && !menu.isCustomGUI())
            highlights.add(new SlotHighlight(leastValuableSlot.get().slotId(), CONFIG.zeroCrownsColor));
    }
}
