package de.redstonia.ravengard.highlighting;

import de.redstonia.ravengard.highlighting.highlighter.*;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SlotHighlighterManager {
    private static final List<SlotHighlighter> highlighters = new ArrayList<>();
    public static void init() {
        highlighters.add(new HealingHighlighter());

        highlighters.add(new BestStatHighlighter());

        highlighters.add(new CrownSwapHighlighter());
        highlighters.add(new ZeroCrownHighlighter());
    }

    public static void render(GuiGraphicsExtractor graphics, AbstractContainerMenu menu) {
        var ravengardMenu = new RavengardContainerMenu(menu);
        List<SlotHighlight> highlights = new LinkedList<>();
        for(var highlighter : highlighters)
            highlighter.appendHighlights(ravengardMenu, highlights);
        highlights.forEach(highlight -> highlight.doHighlight(graphics, menu));
    }

}
