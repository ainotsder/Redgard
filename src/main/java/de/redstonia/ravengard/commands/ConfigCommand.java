package de.redstonia.ravengard.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import de.redstonia.ravengard.config.RedgardConfigManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;

public class ConfigCommand {

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        dispatcher.register(ClientCommands.literal("redgard")
                .then(ClientCommands.literal("config")
                        .executes(context -> {
                            RedgardConfigManager.open();
                            return Command.SINGLE_SUCCESS;
        })));
    }
}
