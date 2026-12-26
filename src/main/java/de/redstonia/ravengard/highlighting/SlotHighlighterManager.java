package de.redstonia.ravengard.highlighting;

import de.redstonia.ravengard.highlighting.highlighter.*;
import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public class SlotHighlighterManager {
    private static final List<SlotHighlighter> highlighters = new ArrayList<>();

    public static void init() {
        highlighters.add(new HealingHighlighter());
        highlighters.add(new BestItemsHighlighter());
        highlighters.add(new ProtectedItemHighlighter());

        highlighters.add(new CrownSwapHighlighter());
        highlighters.add(new ZeroCrownHighlighter());
    }

    public static void render(GuiGraphicsExtractor graphics, AbstractContainerMenu menu, Component title) {
        var ravengardMenu = RavengardContainerMenu.getContainerMenu();
        List<SlotHighlight> highlights = new LinkedList<>();
        for(var highlighter : highlighters)
            highlighter.appendHighlights(ravengardMenu, highlights);
        highlights.stream().filter(highlight -> highlight.slotId() != NOT_FOUND_INDEX).forEach(highlight -> highlight.doHighlight(graphics, menu));
    }
}
