package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import de.redstonia.ravengard.item.tag.ItemCategory;
import de.redstonia.ravengard.item.tag.ItemType;
import de.redstonia.ravengard.item.tag.Rarity;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.minecraft.world.item.ItemStack;

import java.util.Map;
import java.util.Set;
import java.util.UUID;

public interface RavengardItem {

    static RavengardItem getOf(ItemStack itemStack) throws NotARavengardItemException {
        return RavengardItemImpl.getOf(itemStack);
    }

    static RavengardItem getOfOrDummy(ItemStack itemStack) {
        return RavengardItemImpl.getOfOrDummy(itemStack);
    }

    Rarity getRarity();

    ItemType getItemType();

    ItemCategory getItemCategory();

    boolean hasUUID();

    UUID getUUID();

    int getCrownValue();

    Set<RavengardClass> getClasses();

    Map<RavengardAttribute, RavengardAttributeInstance> getAttributes();

    ItemStack getItemStack();

    boolean isDummy();

    boolean isBlueprint();

    boolean isFor(RavengardClass clazz);

    boolean isOf(ItemCategory category);

    boolean isOf(ItemType type);
}
