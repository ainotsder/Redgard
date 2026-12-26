package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemEvaluation;
import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.inventory.RavengardSlot;

import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class BestItemsHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if (CONFIG.enableBestStatHighlighter)
            for (RavengardSlot slot : ItemEvaluation.getBestEquipmentSlots().values()) {
                if (!slot.isEmpty())
                    highlights.add(new SlotHighlight(slot.slotId(), CONFIG.bestStatHighlightColor));
            }
        if (CONFIG.displayStarrableUpgradesInItemTooltip)
            for (RavengardSlot slot : ItemEvaluation.getBestStarrableUpgradeSlots().values()) {
                if (!slot.isEmpty() && !getAlreadyHighlightedSlotIds(highlights).contains(slot.slotId()))
                    highlights.add(new SlotHighlight(slot.slotId(), CONFIG.bestStarrableHighlightColor));
            }
    }
}
