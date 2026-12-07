package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.HealingStats;
import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Consumable extends RavengardItemImpl implements UsageLimited {
    private static final Pattern HEALING_PATTERN = Pattern.compile("^Heals \\+?(\\d+) HP over (\\d+) seconds");
    public final HealingStats healing;

    protected Consumable(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
        this.healing = parseHealing(getItemLore(itemStack));
    }

    private HealingStats parseHealing(List<Component> lore) {
        for (Component line : lore) {
            Matcher matcher = HEALING_PATTERN.matcher(line.getString());
            if (matcher.find()) {
                int healing = NumberUtils.toInt(matcher.group(1), -1);
                int duration = NumberUtils.toInt(matcher.group(2), -1);
                if (healing == -1 || duration == -1)
                    return null;
                return new HealingStats(healing, duration);
            }
        }
        return null;
    }

    public boolean isHealing() {
        return this.healing != null;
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

    @Override
    public String toString() {
        return  "RavengardItem(" +
                "rarity = " + this.rarity + ", " +
                "itemType = " + this.itemType + ", " +
                "uuid = " + (hasUUID() ? this.uuid : "None") + ", " +
                "attributes = " + this.attributes.values() + ", " +
                (isHealing() ? "healing = " + this.healing + ", " : "") +
                "crowns = " + this.crownValue + ", " +
                "classes = " + this.classes +
                ")";
    }
}
