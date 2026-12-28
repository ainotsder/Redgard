package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.inventory.RavengardSlot;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.ItemProtection;
import de.redstonia.ravengard.item.tag.ItemType;

import java.util.Comparator;
import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class CrownSwapHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(List<SlotHighlight> highlights) {
        if (!CONFIG.enableCrownValueHighlighter)
            return;
        var menu = RavengardContainerMenu.getContainerMenu();
        var highlightedIds = getAlreadyHighlightedSlotIds(highlights);
        if (!menu.isCustomGUI()) {
            var containerSlots = menu.slots().stream()
                    .filter(slot -> !menu.isPlayerInventory() && !slot.item().isDummy() && !highlightedIds.contains(slot.slotId()) && slot.item().getCrownValue() > 0)
                    .sorted(Comparator.comparingInt(slot -> ((RavengardSlot)(slot)).item().getCrownValue()).reversed()).toList();
            var playerSlots = menu.slots().stream()
                    .filter(slot -> menu.isPlayerInventory() && !ItemProtection.isItemProtected(slot.item()) && (!slot.item().isDummy() || slot.item().getItemStack().isEmpty()) && !highlightedIds.contains(slot.slotId()))
                    .sorted(Comparator.comparingInt(slot -> slot.item().getCrownValue())).toList();

            for (int i = 0; i < containerSlots.size() && i < playerSlots.size(); i++) {
                var containerSlot = containerSlots.get(i);
                var playerSlot = playerSlots.get(i);

                if (containerSlot.item().getCrownValue() <= playerSlot.item().getCrownValue())
                    break;

                highlights.add(new SlotHighlight(containerSlot.slotId(), CONFIG.swapCrownsColor));
                if (menu.isInventoryFull())
                    highlights.add(new SlotHighlight(playerSlot.slotId(), CONFIG.swapCrownsColor));
            }
        } else if (menu.isShopGUI())
            for (RavengardSlot slot : menu.slots().stream().filter(slot -> !highlightedIds.contains(slot.slotId()) && menu.isPlayerInventory() && slot.item().isOf(ItemType.TRINKET)).toList())
                highlights.add(new SlotHighlight(slot.slotId(), CONFIG.swapCrownsColor));
    }
}
