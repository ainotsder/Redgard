package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class MagicWeapon extends RavengardItemImpl implements Weapon {
    public static final ItemCategory CATEGORY = ItemCategory.WEAPONS;

    protected MagicWeapon(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
    }

    @Override
    public float getDamage() {
        return 0;
    }

    @Override
    public float getAttackSpeed() {
        return 0;
    }
}
