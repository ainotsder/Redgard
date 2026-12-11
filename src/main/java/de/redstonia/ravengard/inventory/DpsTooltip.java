package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import de.redstonia.ravengard.item.type.RavengardItem;
import de.redstonia.ravengard.item.type.Weapon;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Locale;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class DpsTooltip {

    public static void init() {
        ItemTooltipCallback.EVENT.register((itemStack, _, _, lines) -> addDpsToTooltip(itemStack, lines));
    }

    public static void addDpsToTooltip(ItemStack itemStack, List<Component> lore) {
        if (!Redgard.isInsideRavengard() || !CONFIG.displayDpsInItemTooltip)
            return;
        RavengardItem item = RavengardItem.getOfOrDummy(itemStack);
        if (!(item instanceof Weapon weapon))
            return;
        for (int i = 1; i < lore.size(); i++) {
            if (lore.get(i).getString().isBlank() && RavengardAttributeInstance.parseFromItemLoreLine(lore.get(i - 1).getString()) != null) {
                lore.add(i, getDpsTooltip(weapon.getDps()));
                return;
            }
        }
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
}
