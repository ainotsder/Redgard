package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.config.RedgardConfig;
import de.redstonia.ravengard.highlighting.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HealingHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(RavengardContainerMenu menu, List<SlotHighlight> highlights) {
        var healingSlots = getHealingSlots(menu);
        for(int i = 0; i < healingSlots.size(); i++) {
            if(i < 3)
                highlights.add(new SlotHighlight(i, RedgardConfig.bestHealColor));
            highlights.add(new SlotHighlight(i, RedgardConfig.healColor));
        }
    }

    public List<Integer> getHealingSlots(RavengardContainerMenu menu) {
        List<Integer> healingSlots = new ArrayList<>(3);
        for(int slotId = 0; slotId < menu.size(); slotId++) {
            if(menu.getItem(slotId).isHealing())
                healingSlots.add(slotId);
        }
        healingSlots.sort(Comparator.comparingDouble(index -> menu.getItem((int)index).healing.getHealingEffectiveness()).reversed());
        return healingSlots;
    }
}
