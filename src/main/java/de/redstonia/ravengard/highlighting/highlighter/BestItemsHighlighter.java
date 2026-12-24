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
        if (!CONFIG.enableBestStatHighlighter)
            return;
        RavengardSlot[] slots = new RavengardSlot[]{
                ItemEvaluation.getBestMeleeWeaponSlot(),
                ItemEvaluation.getBestRangedWeaponSlot(),
                ItemEvaluation.getBestShieldSlot(),
                ItemEvaluation.getBestChestplateSlot(),
                ItemEvaluation.getBestLeggingsSlot(),
                ItemEvaluation.getBestBootsSlot(),
                ItemEvaluation.getBestNecklaceSlot(),
                ItemEvaluation.getBestEarringSlot(),
                ItemEvaluation.getBestBeltSlot(),
                ItemEvaluation.getBestRingSlot(),
        };
        for (RavengardSlot slot : slots) {
            if (!slot.isEmpty())
                highlights.add(new SlotHighlight(slot.slotId(), CONFIG.bestStatHighlightColor));
        }
    }
}
