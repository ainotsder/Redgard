package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.RavengardSlot;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemProtection;
import de.redstonia.ravengard.item.tag.ItemCategory;

import java.util.Comparator;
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
                        slot.isPlayerInv() && !ItemProtection.isItemProtected(slot.item()) && !slot.item().isDummy() && !slot.item().isOf(ItemCategory.CONSUMABLES) && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() <= 0)
                .toList();
        var leastValuableSlot = menu.slots().stream()
                .filter(slot ->
                        slot.isPlayerInv() && !ItemProtection.isItemProtected(slot.item()) && !slot.item().isDummy() && !slot.item().isOf(ItemCategory.CONSUMABLES) && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() > 0)
                .min(Comparator.comparingInt(slot -> ((RavengardSlot) (slot)).item().getCrownValue()));
        for(var slot : zeroCrownSlots)
            highlights.add(new SlotHighlight(slot.slotId(), CONFIG.zeroCrownsColor));
        if (leastValuableSlot.isPresent() && !menu.isShopGUI() && !menu.isLockBoxGUI() && !menu.isProfileViewGUI())
            highlights.add(new SlotHighlight(leastValuableSlot.get().slotId(), CONFIG.zeroCrownsColor));
    }
}
