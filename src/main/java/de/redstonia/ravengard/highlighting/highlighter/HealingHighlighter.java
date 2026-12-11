package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.item.type.Consumable;
import de.redstonia.ravengard.item.type.RavengardItem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class HealingHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        if (!CONFIG.enableConsumablesHighlighter)
            return;
        var healingSlots = getHealingSlots(menu);
        if(healingSlots.isEmpty())
            return;
        if(menu.isShopGUI()) {
            highlights.add(new SlotHighlight(healingSlots.getFirst(), CONFIG.bestHealColor));
            return;
        }
        for(int i = 0; i < healingSlots.size(); i++) {
            var healingSlot = healingSlots.get(i);
            if(i < 3)
                highlights.add(new SlotHighlight(healingSlot, CONFIG.bestHealColor));
            else
                highlights.add(new SlotHighlight(healingSlot, CONFIG.healColor));
        }
    }

    public List<Integer> getHealingSlots(RavengardContainerMenu menu) {
        List<Integer> healingSlots = new ArrayList<>(3);
        for(int slotId = 0; slotId < menu.size(); slotId++) {
            if (menu.getItem(slotId) instanceof Consumable consumable)
                if(consumable.isHealing())
                    healingSlots.add(slotId);
        }
        healingSlots.sort(Comparator.comparingDouble(index -> ((Consumable) menu.getItem((int)index)).healing.getHealingEffectiveness()).reversed());
        return healingSlots;
    }
}
