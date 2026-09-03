package de.redstonia.ravengard.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;

public class DevTestCommands {
    public static boolean forceIsOnRavengard = false;

    private static LiteralArgumentBuilder<FabricClientCommandSource> getForceSelectClassSubCommand() {
        var forceClassSubCommand = ClientCommands.literal("forceSelectClass");
        for (int i = 0; i < RavengardClass.values().length; i++) {
            final int iCopy = i;
            forceClassSubCommand.then(ClientCommands.literal(RavengardClass.values()[i].toString())
                    .executes(_ -> setClass(iCopy)));
        }
        return forceClassSubCommand;
    }

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        var headCommand = ClientCommands.literal("redgard");

        var debugSubcommandCategory = ClientCommands.literal("debug");
        var devtestCommand = ClientCommands.literal("devtest").executes(DevTestCommands::executeDevTest);
        var forceIsOnRavengardCommand = ClientCommands.literal("forceIsOnRavengard").executes(DevTestCommands::setForceIsOnRavengard);
        var forceSelectClassSCommand = getForceSelectClassSubCommand();

        debugSubcommandCategory.then(devtestCommand);
        debugSubcommandCategory.then(forceIsOnRavengardCommand);
        debugSubcommandCategory.then(forceSelectClassSCommand);

        headCommand.then(debugSubcommandCategory);

        dispatcher.register(headCommand);
    }

    private static int executeDevTest(CommandContext<FabricClientCommandSource> fabricClientCommandSourceCommandContext) {

        return 0;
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
