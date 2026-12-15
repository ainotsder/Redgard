package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.RavengardSlot;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemProtection;

import java.util.Comparator;
import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class CrownSwapHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if (!CONFIG.enableCrownValueHighlighter)
            return;
        if(menu.isShopGUI())
            return;
        if(menu.isLockBoxGUI())
            return;
        if(menu.isProfileViewGUI())
            return;
        var highlightedIds = getAlreadyHighlightedSlotIds(highlights);
        var containerSlots = menu.slots().stream()
                .filter(slot -> !slot.isPlayerInv() && !slot.item().isDummy() && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() > 0)
                .sorted(Comparator.comparingInt(slot -> ((RavengardSlot)(slot)).item().getCrownValue()).reversed()).toList();
        var playerSlots = menu.slots().stream()
                .filter(slot -> slot.isPlayerInv() && !ItemProtection.isItemProtected(slot.item()) && (!slot.item().isDummy() || slot.item().getItemStack().isEmpty()) && !highlightedIds.contains(slot.slotId()))
                .sorted(Comparator.comparingInt(slot -> slot.item().getCrownValue())).toList();

        for(int i = 0; i < containerSlots.size() && i < playerSlots.size(); i++) {
            var containerSlot = containerSlots.get(i);
            var playerSlot = playerSlots.get(i);

            if(containerSlot.item().getCrownValue() <= playerSlot.item().getCrownValue())
                break;

            highlights.add(new SlotHighlight(containerSlot.slotId(), CONFIG.swapCrownsColor));
            highlights.add(new SlotHighlight(playerSlot.slotId(), CONFIG.swapCrownsColor));
        }
    }
}
