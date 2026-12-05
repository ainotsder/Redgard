package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class MagicWeapon extends RavengardItemImpl implements Weapon, Starrable {
    public static final ItemCategory CATEGORY = ItemCategory.WEAPONS;
    private final double statBoost;

    protected MagicWeapon(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
        this.statBoost = parseStatBoost(itemStack);
    }

    @Override
    public float getDamage() {
        return 0;
    }

    @Override
    public float getAttackSpeed() {
        return 0;
    }

    @Override
    public double getStatBoost() {
        return statBoost;
    }

    @Override
    public String toString() {
        return  "RavengardItem(" +
                "rarity = " + this.rarity + ", " +
                "itemType = " + this.itemType + ", " +
                "uuid = " + (hasUUID() ? this.uuid : "None") + ", " +
                "attributes = " + this.attributes.values() + ", " +
                "statBoost = " + this.statBoost + ", " +
                "crowns = " + this.crownValue + ", " +
                "classes = " + this.classes +
                ")";
    }
}
