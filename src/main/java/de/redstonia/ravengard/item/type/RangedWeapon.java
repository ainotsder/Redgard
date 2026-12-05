package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class RangedWeapon extends RavengardItemImpl implements Weapon, Starrable {
    public static final ItemCategory CATEGORY = ItemCategory.WEAPONS;
    private final double statBoost;

    public RangedWeapon(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
        this.statBoost = parseStatBoost(itemStack);
    }

    @Override
    public float getDamage() {
        RavengardAttributeInstance damage = attributes.get(RavengardAttribute.ATTACK_DAMAGE_RANGED);
        if (damage == null)
            return 0;
        return damage.value();
    }

    @Override
    public float getAttackSpeed() {
        RavengardAttributeInstance attackSpeed = attributes.get(RavengardAttribute.ATTACK_SPEED);
        if (attackSpeed == null)
            return 1;
        if (attackSpeed.value() == 0)
            return 1;
        return attackSpeed.value();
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