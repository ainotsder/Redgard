package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.config.RedgardConfig;
import de.redstonia.ravengard.config.RedgardConfigManager;
import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.RavengardSlot;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;

import java.util.Comparator;
import java.util.List;

public class CrownSwapHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        var config = RedgardConfigManager.getInstance();
        if(menu.isShopGUI())
            return;
        if(menu.isLockBoxGUI())
            return;
        var highlightedIds = getAlreadyHighlightedSlotIds(highlights);
        var containerSlots = menu.slots().stream()
                .filter(slot -> !slot.isPlayerInv() && !slot.item().isDummy() && !highlightedIds.contains(slot.slotId()) && slot.item().crowns > 0)
                .sorted(Comparator.comparingInt(slot -> ((RavengardSlot)(slot)).item().crowns).reversed()).toList();
        var playerSlots = menu.slots().stream()
                .filter(slot -> slot.isPlayerInv() && (!slot.item().isDummy() || slot.item().mcStack.isEmpty()) && !highlightedIds.contains(slot.slotId()))
                .sorted(Comparator.comparingInt(slot -> slot.item().crowns)).toList();

        for(int i = 0; i < containerSlots.size() && i < playerSlots.size(); i++) {
            var containerSlot = containerSlots.get(i);
            var playerSlot = playerSlots.get(i);

            if(containerSlot.item().crowns <= playerSlot.item().crowns)
                break;

            highlights.add(new SlotHighlight(containerSlot.slotId(), config.swapCrownsColor));
            highlights.add(new SlotHighlight(playerSlot.slotId(), config.swapCrownsColor));
        }
    }
}
