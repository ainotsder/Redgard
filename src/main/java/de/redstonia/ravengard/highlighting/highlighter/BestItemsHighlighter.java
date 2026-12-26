package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.*;
import de.redstonia.ravengard.team.RavengardPlayer;

import java.util.List;
import java.util.Map;

import static de.redstonia.ravengard.Redgard.CONFIG;
import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public class BestItemsHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if (CONFIG.enableBestStatHighlighter)
            for (RavengardSlot slot : ItemEvaluation.getBestEquipmentSlots().values()) {
                if (!slot.isEmpty())
                    highlights.add(new SlotHighlight(slot.slotId(), CONFIG.bestStatHighlightColor));
            }
        if (CONFIG.displayStarrableUpgradesInItemTooltip && Redgard.getSelectedClass().equals(InventoryButtons.getSelectedDisplayClass()))
            for (RavengardSlot slot : ItemEvaluation.getBestStarrableUpgradeSlots().values()) {
                if (!slot.isEmpty() && !getAlreadyHighlightedSlotIds(highlights).contains(slot.slotId()))
                    highlights.add(new SlotHighlight(slot.slotId(), CONFIG.bestStarrableHighlightColor));
            }

        if (CONFIG.displayTeammateUpgradesInItemTooltip && Redgard.getSelectedClass().equals(InventoryButtons.getSelectedDisplayClass()))
            for (Map.Entry<RavengardPlayer, Map<EquipmentSlots, RavengardSlot>> player : ItemEvaluation.getTeammateEquipmentUpgradeSlots().entrySet()) {
                for (RavengardSlot slot : player.getValue().values()) {
                    if (!slot.isEmpty() && !(slot.slotId() == NOT_FOUND_INDEX) && !getAlreadyHighlightedSlotIds(highlights).contains(slot.slotId()))
                        highlights.add(new SlotHighlight(slot.slotId(), CONFIG.bestTeammateUpgradeHighlightColor));
                }
            }
    }
}
