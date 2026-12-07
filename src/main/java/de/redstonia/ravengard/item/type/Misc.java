package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import net.minecraft.world.item.ItemStack;

public class Misc extends RavengardItemImpl implements UsageLimited {

    protected Misc(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
    }

    @Override
    public boolean hasUsageLimit() {
        return getRemainingUsages() >= 1;
    }

    @Override
    public int getRemainingUsages() {
        RavengardAttributeInstance usages = attributes.get(RavengardAttribute.REMAINING_USAGES);
        if (usages == null)
            return 0;
        return (int) usages.value();
    }
}
