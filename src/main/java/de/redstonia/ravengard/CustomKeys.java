package de.redstonia.ravengard;

import static de.redstonia.ravengard.Redgard.CLIENT;

import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.ContainerInput;

public final class CustomKeys {
	private static final KeyMapping.Category DUNGEON = KeyMapping.Category
			.register(Identifier.fromNamespaceAndPath("redgard", "dungeon"));

	public static final KeyMapping ALTERNATE_DROP_KEY = KeyMappingHelper.registerKeyMapping(
			new KeyMapping("key.redgard.alternatedrop", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, DUNGEON));
	
	public static void init() {/*Right now empty still being called for the static init*/}
	
	public static void tick() {
		//tickAlternateDrop();
	}

	@SuppressWarnings("unused")
	private static void tickAlternateDrop() {
		final LocalPlayer player = CLIENT.player;
		while (ALTERNATE_DROP_KEY.consumeClick()) {
			if (CLIENT.gui.screen() != null)
				continue;
			// Might need to add a check here for isServerControlledInventory to ensure the
			// anticheat doesen't ban a player for using this
			if (!player.isSpectator())
				CLIENT.gameMode.handleContainerInput(player.inventoryMenu.containerId,
						player.getInventory().getSelectedSlot() + 36, CLIENT.hasControlDown() ? 1 : 0,
						ContainerInput.THROW, player);
		}
	}
}
