package de.redstonia.ravengard.commands;

import com.mojang.brigadier.CommandDispatcher;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.RavengardItem;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;

public class DevTestCommand {

	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
		dispatcher.register(ClientCommands.literal("redgarddevtest").executes(context -> {
			context.getSource().sendFeedback(Component.literal(Redgard.getSelectedClass().toString()));
			return 0;
		}));
	}
}
