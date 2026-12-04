package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class Accessory extends RavengardItemImpl {
    public static final ItemCategory CATEGORY = ItemCategory.ACCESSORIES;

    protected Accessory(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
    }
}
