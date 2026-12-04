package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.RavengardSlot;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;

import java.util.Comparator;
import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class CrownSwapHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if(menu.isShopGUI())
            return;
        if(menu.isLockBoxGUI())
            return;
        var highlightedIds = getAlreadyHighlightedSlotIds(highlights);
        var containerSlots = menu.slots().stream()
                .filter(slot -> !slot.isPlayerInv() && !slot.item().isDummy() && !highlightedIds.contains(slot.slotId()) && slot.item().crownValue > 0)
                .sorted(Comparator.comparingInt(slot -> ((RavengardSlot)(slot)).item().crownValue).reversed()).toList();
        var playerSlots = menu.slots().stream()
                .filter(slot -> slot.isPlayerInv() && (!slot.item().isDummy() || slot.item().itemStack.isEmpty()) && !highlightedIds.contains(slot.slotId()))
                .sorted(Comparator.comparingInt(slot -> slot.item().crownValue)).toList();

        for(int i = 0; i < containerSlots.size() && i < playerSlots.size(); i++) {
            var containerSlot = containerSlots.get(i);
            var playerSlot = playerSlots.get(i);

            if(containerSlot.item().crownValue <= playerSlot.item().crownValue)
                break;

            highlights.add(new SlotHighlight(containerSlot.slotId(), CONFIG.swapCrownsColor));
            highlights.add(new SlotHighlight(playerSlot.slotId(), CONFIG.swapCrownsColor));
        }
    }
}
