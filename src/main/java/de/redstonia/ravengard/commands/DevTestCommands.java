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
    public static boolean renderSlotIds = false;

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        var headCategory = ClientCommands.literal("redgard");

        var debugCategory = ClientCommands.literal("debug");
        var devtestCommand = ClientCommands.literal("devtest").executes(DevTestCommands::executeDevTest);
        var forceIsOnRavengardCommand = ClientCommands.literal("forceIsOnRavengard")
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::setForceIsOnRavengard));
        var toggleSlotIdRenderingCommand = ClientCommands.literal("toggleSlotIdRendering").executes(DevTestCommands::toggleSlotIdRendering);
        var forceSelectClassSCommand = getForceSelectClassSubCommand();

        debugCategory.then(devtestCommand);
        debugCategory.then(forceIsOnRavengardCommand);
        debugCategory.then(forceSelectClassSCommand);
        debugCategory.then(toggleSlotIdRenderingCommand);

        headCategory.then(debugCategory);

        dispatcher.register(headCategory);
    }

    private static int toggleSlotIdRendering(CommandContext<FabricClientCommandSource> context) {
        renderSlotIds = !renderSlotIds;
        return Command.SINGLE_SUCCESS;
    }

    private static int executeDevTest(CommandContext<FabricClientCommandSource> context) {

        return Command.SINGLE_SUCCESS;
    }

    private static LiteralArgumentBuilder<FabricClientCommandSource> getForceSelectClassSubCommand() {
        var forceClassSubCommand = ClientCommands.literal("forceSelectClass");
        for (int i = 0; i < RavengardClass.values().length; i++) {
            final int iCopy = i;
            forceClassSubCommand.then(ClientCommands.literal(RavengardClass.values()[i].toString())
                    .executes(_ -> setClass(iCopy)));
        }
        return forceClassSubCommand;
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
