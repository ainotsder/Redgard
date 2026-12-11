package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.fabricmc.loader.impl.util.StringUtil;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class InventoryButtons {
    private static RavengardClass selectedDisplayClass = Redgard.getSelectedClass();

    public static List<Button> createInventoryButtons(int buttonSize) {
        List<Button> buttons = new ArrayList<>();
        for (RavengardClass clazz : RavengardClass.values()) {
            if (clazz == RavengardClass.NONE || clazz == RavengardClass.SHAMAN) continue; // Shaman is not added yet, therefore skipped for now
            Button button = Button.builder(
                    Component.literal(
                            String.valueOf(clazz.playerPrefix)).withStyle(
                                    Style.EMPTY.withFont(new FontDescription.Resource(
                                            Identifier.fromNamespaceAndPath("hypixel_ravengard", "ravengard"))
                                    )
                            ),
                            _ -> selectedDisplayClass = clazz
                    )
                    .size(buttonSize, buttonSize)
                    .tooltip(Tooltip.create(Component.literal(StringUtil.capitalize(clazz.name().toLowerCase()))
                            .append(Component.translatable(Redgard.getSelectedClass() == clazz ? "redgard.features.you_play_this_class" : "")
                                    .withColor(TextColor.GRAY))))
                    .build();
            buttons.add(button);
        }
        return buttons;
    }

    public static void resetSelectedDisplayClass() {
        selectedDisplayClass = Redgard.getSelectedClass();
    }

    public static RavengardClass getSelectedDisplayClass() {
        return selectedDisplayClass;
    }
}
