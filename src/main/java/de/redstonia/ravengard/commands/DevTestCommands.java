package de.redstonia.ravengard.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.context.CommandContext;
import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;

public class DevTestCommands {
	public static boolean forceIsOnRavengard = false;

	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
		var forceClassSubCommand = ClientCommands.literal("forceClass");
		for(int i = 0; i < RavengardClass.values().length; i++) {
			final int iCopy = i;
			forceClassSubCommand.then(ClientCommands.literal(RavengardClass.values()[i].toString())
					.executes(_ -> setClass(iCopy)));
		}

		dispatcher.register(ClientCommands.literal("redgard")
				.then(ClientCommands.literal("debug")
						.then(ClientCommands.literal("devtest")
								.executes(context -> {
									return 0;
								}))
						.then(ClientCommands.literal("forceIsOnRavengard")
								.then(ClientCommands.argument("enable", BoolArgumentType.bool())
									.executes(DevTestCommands::setForceIsOnRavengard)))
						.then(forceClassSubCommand))
		);
	}

	private static int setForceIsOnRavengard(CommandContext<FabricClientCommandSource> context) {
		forceIsOnRavengard = BoolArgumentType.getBool(context, "enable");
		return Command.SINGLE_SUCCESS;
	}

	private static int setClass(int i) {
		Redgard.forceSetSelectedClass(RavengardClass.values()[i]);
		return Command.SINGLE_SUCCESS;
	}
}
