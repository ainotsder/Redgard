package de.redstonia.ravengard.highlighting.highlighter;

import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlight;
import de.redstonia.ravengard.highlighting.SlotHighlighter;
import de.redstonia.ravengard.inventory.InventoryButtons;
import de.redstonia.ravengard.item.type.*;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.tag.ItemCategory;
import de.redstonia.ravengard.item.tag.ItemType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import static de.redstonia.ravengard.Redgard.CONFIG;

@Deprecated
public class BestStatHighlighter implements SlotHighlighter {

    @Override
    public void appendHighlights(List<SlotHighlight> highlights) {
        if (!CONFIG.enableBestStatHighlighter)
            return;
        var menu = RavengardContainerMenu.getContainerMenu();
        final var selectedClass = InventoryButtons.getSelectedDisplayClass();
        var bestItems = getBestItemHandlers(menu);

        for (int slotId = menu.size() - 1; slotId >= 0; slotId--) {
            var item = menu.getItem(slotId);
            if (item.isDummy())
                continue;
            if (!item.isFor(selectedClass))
                continue;
            for (var bestItem : bestItems)
                bestItem.updateBestItem(slotId, item);
        }

        bestItems.forEach(handler -> {
            if (handler.getBestItemId() == -1)
                return;
            highlights.add(new SlotHighlight(handler.getBestItemId(), CONFIG.bestStatHighlightColor));
        });
    }

    private List<BestItemHandler> getBestItemHandlers(RavengardContainerMenu menu) {
        List<BestItemHandler> bestItemHandlers = new ArrayList<>(11);

        bestItemHandlers.add(new BestItemHandler(ItemCategory.WEAPONS, null, this::bestMeleeWeaponComparator, -1, RavengardItem.getOfOrDummy(ItemStack.EMPTY)));
        bestItemHandlers.add(new BestItemHandler(ItemCategory.WEAPONS, null, this::bestRangedWeaponComparator, -1, RavengardItem.getOfOrDummy(ItemStack.EMPTY)));

        //bestItemHandlers.add(new BestItemHandler(ItemCategory.ARMOR, ItemType.HELMET, this::bestArmorComparator, menu.getHelmetSlotId(), menu.getHelmetItem()));
        bestItemHandlers.add(new BestItemHandler(ItemCategory.ARMOR, ItemType.CHESTPLATE, this::bestArmorComparator, menu.getChestplateSlotId(), menu.getChestplateItem()));
        bestItemHandlers.add(new BestItemHandler(ItemCategory.ARMOR, ItemType.LEGGINGS, this::bestArmorComparator, menu.getLeggingsSlotId(), menu.getLeggingsItem()));
        bestItemHandlers.add(new BestItemHandler(ItemCategory.ARMOR, ItemType.BOOTS, this::bestArmorComparator, menu.getBootsSlotId(), menu.getBootsItem()));
        bestItemHandlers.add(new BestItemHandler(ItemCategory.ARMOR, ItemType.SHIELD, this::bestArmorComparator, menu.getShieldSlotId(), menu.getShieldItem()));

        bestItemHandlers.add(new BestItemHandler(ItemCategory.ACCESSORIES, ItemType.EARRING,
                (newItem, bestItem) ->
                        this.bestAccessoryComparator(newItem, bestItem, RavengardAttribute.ABILITY_COOLDOWN_REDUCTION),
                menu.getEarringSlotId(), menu.getEarringItem()));

        bestItemHandlers.add(new BestItemHandler(ItemCategory.ACCESSORIES, ItemType.NECKLACE,
                (newItem, bestItem) ->
                        this.bestAccessoryComparator(newItem, bestItem, RavengardAttribute.STAMINA_REGEN),
                menu.getNecklaceSlotId(), menu.getNecklaceItem()));

        bestItemHandlers.add(new BestItemHandler(ItemCategory.ACCESSORIES, ItemType.BELT,
                (newItem, bestItem) ->
                        this.bestAccessoryComparator(newItem, bestItem, RavengardAttribute.DEFENSE),
                menu.getBeltSlotId(), menu.getBeltItem()));

        bestItemHandlers.add(new BestItemHandler(ItemCategory.ACCESSORIES, ItemType.RING,
                (newItem, bestItem) ->
                        this.bestAccessoryComparator(newItem, bestItem, RavengardAttribute.ATTACK_DAMAGE),
                menu.getRingSlotId(), menu.getRingItem()));

        return bestItemHandlers;
    }

    private boolean bestAccessoryComparator(RavengardItem item, RavengardItem bestItem, RavengardAttribute attribute) {
        if (bestItem.isDummy())
            return true;

        var attributeInstance = item.getAttributes().get(attribute);
        if (attributeInstance == null)
            return false;

        return attributeInstance.value() > bestItem.getAttributes().get(attribute).value();
    }

    private boolean bestArmorComparator(RavengardItem newItem, RavengardItem bestItem) {
        if (bestItem.isDummy())
            return true;
        if (newItem instanceof Armor armorItem)
            return armorItem.getDefense() > ((Armor) bestItem).getDefense();
        return false;
    }

    private boolean bestMeleeWeaponComparator(RavengardItem newItem, RavengardItem bestItem) {
        if (newItem instanceof MeleeWeapon)
            return bestWeaponComparator(newItem, bestItem);
        return false;
    }

    private boolean bestRangedWeaponComparator(RavengardItem newItem, RavengardItem bestItem) {
        if (newItem instanceof RangedWeapon)
            return bestWeaponComparator(newItem, bestItem);
        return false;
    }

    private boolean bestWeaponComparator(RavengardItem newItem, RavengardItem bestItem) {
        if (bestItem.isDummy())
            return true;
        if (newItem instanceof Weapon weaponItem)
            return weaponItem.getDps() > ((Weapon) bestItem).getDps();
        return false;
    }


    //Find better names for class and methods
    private static class BestItemHandler {
        private final ItemCategory category;
        private final ItemType type;
        private int bestItemId;
        private RavengardItem bestItem;

        private final BiFunction<RavengardItem, RavengardItem, Boolean> itemComparator;

        public BestItemHandler(
                @Nullable ItemCategory category,
                @Nullable ItemType type,
                @NotNull BiFunction<RavengardItem, RavengardItem, Boolean> itemComparator,
                int defaultSlotId,
                @NotNull RavengardItem defaultStack) {
            this.category = category;
            this.type = type;
            this.itemComparator = itemComparator;
            if(!defaultStack.isDummy() && validateTypeAndCategory(defaultStack) && defaultStack.isFor(InventoryButtons.getSelectedDisplayClass())) {
                this.bestItemId = defaultSlotId;
                this.bestItem = defaultStack;
            }else {
                this.bestItemId = -1;
                this.bestItem = RavengardItem.getOfOrDummy(ItemStack.EMPTY);
            }

        }

        private boolean validateTypeAndCategory(RavengardItem item) {
            return (category == null || item.isOf(category)) && (type == null || item.isOf(type));
        }

        public void updateBestItem(int newItemId, RavengardItem newItem) {
            if(!validateTypeAndCategory(newItem))
                return;

            if (this.itemComparator.apply(newItem, this.bestItem)) {
                this.bestItemId = newItemId;
                this.bestItem = newItem;
            }
        }

        public int getBestItemId() {
            return bestItemId;
        }
    }
}
