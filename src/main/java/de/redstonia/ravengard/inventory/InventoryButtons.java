package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import de.redstonia.ravengard.team.Players;
import net.fabricmc.loader.impl.util.StringUtil;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.*;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class InventoryButtons {
    private static RavengardClass selectedDisplayClass = Redgard.getSelectedClass();

    public static List<Button> createInventoryButtons(int buttonSize) {
        List<Button> buttons = new ArrayList<>();
        for (RavengardClass clazz : RavengardClass.values()) {
            if (clazz == RavengardClass.NONE) continue;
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
                            .append(createPlayersPlayThisClassHints(clazz))))
                    .build();
            buttons.add(button);
        }
        return buttons;
    }

    private static Component createPlayersPlayThisClassHints(RavengardClass clazz) {
        MutableComponent hintComponent = Component.translatable(Redgard.getSelectedClass() == clazz ? "redgard.features.you_play_this_class" : "")
                .withColor(TextColor.GRAY);
        if (!Redgard.isInDungeon())
            return hintComponent;
        for (var player : Players.getTeamPlayers()) {
            hintComponent.append(Component.translatable(player.getSelectedClass() == clazz ? "redgard.features.they_play_this_class" : "",
                            Component.literal(player.getName()).withColor(TextColor.AQUA))
                    .withColor(TextColor.GRAY));
        }
        for (var player : Players.getNearbyPlayers()) {
            hintComponent.append(Component.translatable(player.getSelectedClass() == clazz ? "redgard.features.they_play_this_class" : "",
                            Component.literal(player.getName()).withColor(TextColor.RED))
                    .withColor(TextColor.GRAY));
        }
        return hintComponent;
    }

    public static void resetSelectedDisplayClass() {
        selectedDisplayClass = Redgard.getSelectedClass();
    }

    public static RavengardClass getSelectedDisplayClass() {
        return selectedDisplayClass;
    }
}
