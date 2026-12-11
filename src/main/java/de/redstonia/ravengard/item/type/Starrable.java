package de.redstonia.ravengard.item.type;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import java.util.NoSuchElementException;

public interface Starrable {

    double getStatBoost();

    default double parseStatBoost(ItemStack itemStack) {
        try {
            CustomData customData = itemStack.get(DataComponents.CUSTOM_DATA);
            return customData.copyTag().get("stat_boost").asDouble().get();
        } catch (NoSuchElementException | NullPointerException e) {
            return 1;
        }
    }
}
