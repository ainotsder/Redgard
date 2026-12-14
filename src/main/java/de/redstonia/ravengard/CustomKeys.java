package de.redstonia.ravengard;

import com.mojang.blaze3d.platform.InputConstants;

import de.redstonia.ravengard.inventory.ItemProtection;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

import static de.redstonia.ravengard.Redgard.CLIENT;

public final class CustomKeys {
    private static final KeyMapping.Category REDGARD_CATEGORY = KeyMapping.Category.register(Redgard.id("redgard_keys"));
    public static final KeyMapping ITEM_PROTECTION_KEY = KeyMappingHelper.registerKeyMapping(
            new KeyMapping("key.redgard.item_protection_key",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.UNKNOWN.getValue(),
                    REDGARD_CATEGORY
            )
    );

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(_ -> tick());
    }

    public static void tick() {
        if (!Redgard.isInsideRavengard())
            return;
        if (ITEM_PROTECTION_KEY.consumeClick())
            if (CLIENT.player != null && CLIENT.gui.screen() == null)
                ItemProtection.toggleItemProtection(CLIENT.player.getActiveItem());
    }
}
