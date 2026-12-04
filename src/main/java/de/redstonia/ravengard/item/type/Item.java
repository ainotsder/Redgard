package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.tag.ItemCategory;
import de.redstonia.ravengard.item.tag.ItemType;
import de.redstonia.ravengard.item.tag.RavengardClass;

public interface Item {

    boolean isDummy();

    boolean isFor(RavengardClass clazz);

    boolean isOf(ItemCategory category);

    boolean isOf(ItemType type);
}
