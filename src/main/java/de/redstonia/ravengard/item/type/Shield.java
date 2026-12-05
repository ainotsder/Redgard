package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Shield extends RavengardItemImpl implements Protection {
    public static final ItemCategory CATEGORY = ItemCategory.ARMOR;
    private static final Pattern SHIELD_DEFENSE_PATTERN = Pattern.compile("Mitigates ([\\d.]+)% of incoming damage");
    private final float defense;

    protected Shield(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
        this.defense = parseDefense(getItemLore(itemStack));
    }

    protected float parseDefense(List<Component> lore) {
        for (Component line : lore) {
            Matcher matcher = SHIELD_DEFENSE_PATTERN.matcher(line.getString());
            if (matcher.find())
                return NumberUtils.toFloat(matcher.group(1), 0);
        }
        return 0;
    }

    @Override
    public float getDefense() {
        return defense;
    }
}
