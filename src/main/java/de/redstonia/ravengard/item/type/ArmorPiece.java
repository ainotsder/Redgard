package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.world.item.ItemStack;

public class ArmorPiece extends RavengardItemImpl implements Armor, Starrable {
    public static final ItemCategory CATEGORY = ItemCategory.ARMOR;
    private final double statBoost;

    protected ArmorPiece(ItemStack itemStack) throws NotARavengardItemException {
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
