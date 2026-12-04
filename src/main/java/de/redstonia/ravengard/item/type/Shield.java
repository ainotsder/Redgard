package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class Shield extends RavengardItemImpl {
    public static final ItemCategory CATEGORY = ItemCategory.WEAPONS;

    protected Shield(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
    }
}
