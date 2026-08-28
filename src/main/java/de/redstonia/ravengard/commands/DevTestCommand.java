package de.redstonia.ravengard.commands;

import com.mojang.brigadier.CommandDispatcher;

import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.RavengardItem;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.network.chat.Component;

public class DevTestCommand {

	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
		dispatcher.register(ClientCommands.literal("redgarddevtest").executes(context -> {
			try {
				var item = new RavengardItem(context.getSource().getPlayer().getMainHandItem());
				context.getSource().sendFeedback(Component.literal(item.toString()));
			} catch (NotARavengardItemException e) {
				context.getSource().sendError(Component.literal("Fail lol"));
				e.printStackTrace();
			}
			
			return 0;
		}));
	}
}
