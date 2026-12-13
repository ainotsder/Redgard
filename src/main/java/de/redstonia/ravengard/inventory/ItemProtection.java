package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.config.RedgardConfigManager;
import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import static de.redstonia.ravengard.Redgard.CONFIG;

public class ItemProtection {

    public static boolean isItemProtected(ItemStack itemStack) {
        return isItemProtected(RavengardItem.getOfOrDummy(itemStack));
    }

    public static boolean isItemProtected(RavengardItem item) {
        if (!item.hasUUID())
            return false;
        return CONFIG.protectedItemUUIDs.contains(item.getUUID());
    }

    public static void toggleItemProtection(ItemStack itemStack) {
        toggleItemProtection(RavengardItem.getOfOrDummy(itemStack));
    }

    public static void toggleItemProtection(RavengardItem item) {
        if (!item.hasUUID()) {
            Redgard.sendClientMessage(Component.translatable("redgard.features.item_protectiom.no_uuid", item.getItemStack().getHoverName()));
            return;
        }
        if (CONFIG.protectedItemUUIDs.contains(item.getUUID()))
            removeItemFromProtected(item);
        else
            addItemToProtected(item);
    }

    private static void addItemToProtected(RavengardItem item) {
        CONFIG.protectedItemUUIDs.add(item.getUUID());
        RedgardConfigManager.save();
        Redgard.sendClientMessage(Component.translatable("redgard.features.item_protectiom.added", item.getItemStack().getHoverName()));
    }

    private static void removeItemFromProtected(RavengardItem item) {
        CONFIG.protectedItemUUIDs.remove(item.getUUID());
        RedgardConfigManager.save();
        Redgard.sendClientMessage(Component.translatable("redgard.features.item_protectiom.removed", item.getItemStack().getHoverName()));
    }
}
