package de.redstonia.ravengard;

import de.redstonia.ravengard.commands.ForceSelectClassCommand;
import de.redstonia.ravengard.highlighting.SlotHighlighterManager;
import de.redstonia.ravengard.item.tag.RavengardClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mojang.brigadier.CommandDispatcher;

import de.redstonia.ravengard.commands.DevTestCommand;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.world.item.Items;

public class Redgard implements ClientModInitializer {

	public static final Logger LOGGER = LoggerFactory.getLogger("redgard");
	public static final Minecraft CLIENT = Minecraft.getInstance();
	private static RavengardClass forcedClass = null;

	@Override
	public void onInitializeClient() {
		LOGGER.info("Starting");
		CustomKeys.init();
		SlotHighlighterManager.init();

		ClientTickEvents.END_LEVEL_TICK.register(_ -> {
			CustomKeys.tick();
		});
		ClientCommandRegistrationCallback.EVENT.register(this::registerCommands);
		LOGGER.info("Started");
	}

	private void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
		DevTestCommand.register(dispatcher, registryAccess);
		ForceSelectClassCommand.register(dispatcher, registryAccess);
	}
	public static void forceSetSelectedClass(RavengardClass clazz) {
		forcedClass = clazz;
	}
	public static RavengardClass getSelectedClass() {
		if(forcedClass != null)
			return forcedClass;
		return RavengardClass.ASSASSIN; //TODO
	}
	
	@SuppressWarnings("unused")
	public static boolean isInsideDungeon() {
		if(CLIENT.player == null)
			return false;
		//TODO: REMOVE here because of dev testing
		if(true)
			return true;
		var fixedHelperItem = CLIENT.player.inventoryMenu.getSlot(44).getItem();
		return (fixedHelperItem.is(Items.COMPASS) || fixedHelperItem.is(Items.ARROW));
	}

}
