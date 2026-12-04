package de.redstonia.ravengard.item.type;

import de.redstonia.ravengard.item.HealingStats;
import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.tag.ItemCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.List;

public class Consumable extends RavengardItemImpl {
    public static final ItemCategory CATEGORY = ItemCategory.CONSUMABLES;
    public final HealingStats healing;

    protected Consumable(ItemStack itemStack) throws NotARavengardItemException {
        super(itemStack);
        this.healing = parseHealing(getItemLore(itemStack));
    }

    private HealingStats parseHealing(List<Component> lore) {
        for (Component loreLine : lore) {
            String healingLine = loreLine.getString().strip();
            if (healingLine.startsWith("Heals")) {
                String[] healingLineSplit = healingLine.split(" ");
                if (healingLineSplit.length != 6)
                    return null;

                int healing = NumberUtils.toInt(healingLineSplit[1].substring(1), -1);
                int duration = NumberUtils.toInt(healingLineSplit[4], -1);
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
}
