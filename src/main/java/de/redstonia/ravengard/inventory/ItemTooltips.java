package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.commands.DevTestCommands;
import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import de.redstonia.ravengard.item.type.RavengardItem;
import de.redstonia.ravengard.item.type.Starrable;
import de.redstonia.ravengard.item.type.Weapon;
import de.redstonia.ravengard.team.RavengardPlayer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import static de.redstonia.ravengard.Redgard.CONFIG;
import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public class ItemTooltips {
    private static int lineNumber;

    public static void init() {
        ItemTooltipCallback.EVENT.register((itemStack, _, _, lines) -> extendItemTooltip(RavengardItem.getOfOrDummy(itemStack), lines));
    }

    private static void extendItemTooltip(RavengardItem itemStack, List<Component> lore) {
        lineNumber = getLineNumberAfterAttributes(lore);
        addDpsToTooltip(itemStack, lore);
        addStarUpgradesToTooltip(itemStack, lore);
        addTeammateUpgradesToTooltip(itemStack, lore);
        if (DevTestCommands.showParserExceptions)
            addExceptionToTooltip(itemStack, lore);
    }

    private static int getLineNumberAfterAttributes(List<Component> lore) {
        for (int i = 1; i < lore.size(); i++) {
            if (lore.get(i).getString().isBlank() && RavengardAttributeInstance.parseFromItemLoreLine(lore.get(i - 1).getString()) != null)
                return i;
        }
        return lore.size();
    }

    private static void addDpsToTooltip(RavengardItem item, List<Component> lore) {
        if (!Redgard.isInsideRavengard() || !CONFIG.displayDpsInItemTooltip)
            return;
        if (!(item instanceof Weapon weapon))
            return;
        lore.add(lineNumber, getDpsTooltip(weapon.getDps()));
        lineNumber++;
    }

    public static Component getDpsTooltip(float dps) {
        return Component.empty().withStyle(Style.EMPTY.withItalic(false).withColor(TextColor.RED))
                .append(Component.literal(String.valueOf('\ue003')).withStyle(
                        Style.EMPTY.withFont(new FontDescription.Resource(
                                Identifier.fromNamespaceAndPath("hypixel_ravengard", "ravengard"))
                        )))
                .append(Component.literal(String.format(Locale.ENGLISH, "%.1f ", dps)))
                .append(Component.translatable("redgard.features.dps").withColor(TextColor.WHITE));
    }

    private static void addStarUpgradesToTooltip(RavengardItem item, List<Component> lore) {
        if (!Redgard.isInsideRavengard() || !CONFIG.displayStarrableUpgradesInItemTooltip)
            return;
        if (!(item instanceof Starrable) || !Redgard.getSelectedClass().equals(InventoryButtons.getSelectedDisplayClass()))
            return;
        for (RavengardSlot slot : ItemEvaluation.getBestStarrableUpgradeSlots().values()) {
            if (!item.getItemStack().equals(slot.item().getItemStack()) || ItemEvaluation.getBestEquipmentSlots().containsValue(slot))
                continue;
            lore.add(lineNumber, getStarUpgradeTooltip());
            lineNumber++;
            return;
        }
    }

    public static Component getStarUpgradeTooltip() {
        return Component.empty().withStyle(Style.EMPTY.withItalic(false).withColor(TextColor.DARK_PURPLE))
                .append(Component.literal(String.valueOf('\uf254')).withStyle(
                        Style.EMPTY.withFont(new FontDescription.Resource(
                                Identifier.fromNamespaceAndPath("hypixel_ravengard", "ravengard"))
                        )))
                .append(Component.translatable("redgard.features.starrable_upgrade").withColor(TextColor.WHITE));
    }

    private static void addTeammateUpgradesToTooltip(RavengardItem item, List<Component> lore) {
        if (!Redgard.isInsideRavengard() || !CONFIG.displayTeammateUpgradesInItemTooltip)
            return;
        for (Map.Entry<RavengardPlayer, Map<EquipmentSlots, RavengardSlot>> player : ItemEvaluation.getTeammateEquipmentUpgradeSlots().entrySet()) {
            for (RavengardSlot slot : player.getValue().values()) {
                if (slot.slotId() == NOT_FOUND_INDEX || !item.getItemStack().equals(slot.item().getItemStack()) || ItemEvaluation.getBestEquipmentSlots().containsValue(slot))
                    continue;
                lore.add(lineNumber, getTeammateUpgradeTooltip(player.getKey()));
                lineNumber++;
                return;
            }
        }
    }

    public static Component getTeammateUpgradeTooltip(RavengardPlayer player) {
        return Component.empty().withStyle(Style.EMPTY.withItalic(false).withColor(TextColor.YELLOW))
                .append(Component.literal(String.valueOf('\ue004')).withStyle(
                        Style.EMPTY.withFont(new FontDescription.Resource(
                                Identifier.fromNamespaceAndPath("hypixel_ravengard", "ravengard"))
                        )))
                .append(Component.translatable("redgard.features.teammate_upgrade", player.getNameComponent()).withColor(TextColor.WHITE));
    }

    private static void addExceptionToTooltip(RavengardItem item, List<Component> lore) {
        try {
            if (item.isDummy())
                RavengardItem.getOf(item.getItemStack());
        } catch (NotARavengardItemException exception) {
            lore.add(Component.literal("Parser Exception: " + exception.getMessage()));
        }
    }
}
