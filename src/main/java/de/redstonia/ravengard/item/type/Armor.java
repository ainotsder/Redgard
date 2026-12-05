package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class Armor extends RavengardItemImpl implements Protection, Starrable {
    public static final ItemCategory CATEGORY = ItemCategory.ARMOR;
    private final double statBoost;

    protected Armor(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
        this.statBoost = parseStatBoost(itemStack);
    }

    @Override
    public float getDefense() {
        var defense = this.attributes.get(RavengardAttribute.DEFENSE);
        if(defense == null)
            return 0;
        return defense.value();
    }

    @Override
    public double getStatBoost() {
        return statBoost;
    }
}
