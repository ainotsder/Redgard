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
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.Optional;

import static de.redstonia.ravengard.Redgard.REDGARD_DEBUG_CHAT_MESSAGE_PREFIX;

public class DevTestCommands {
    public static boolean forceIsOnRavengard = false;
    public static boolean renderSlotIds = false;

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        var headCategory = ClientCommands.literal("redgard");

        var debugCategory = ClientCommands.literal("debug");
        var devtestCommand = ClientCommands.literal("devtest").then(ClientCommands.argument("player", EntityArgument.players())).
                executes(DevTestCommands::executeDevTest);
        var forceIsOnRavengardCommand = ClientCommands.literal("forceIsOnRavengard")
                .executes(DevTestCommands::setForceIsOnRavengard)
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::setForceIsOnRavengard));
        var toggleSlotIdRenderingCommand = ClientCommands.literal("toggleSlotIdRendering")
                .executes(DevTestCommands::toggleSlotIdRendering)
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::toggleSlotIdRendering));
        var forceSelectClassSCommand = getForceSelectClassSubCommand();

        debugCategory.then(devtestCommand);
        debugCategory.then(forceIsOnRavengardCommand);
        debugCategory.then(forceSelectClassSCommand);
        debugCategory.then(toggleSlotIdRenderingCommand);

        headCategory.then(debugCategory);

        dispatcher.register(headCategory);
    }

    private static LiteralArgumentBuilder<FabricClientCommandSource> getForceSelectClassSubCommand() {
        var forceClassSubCommand = ClientCommands.literal("forceSelectClass");
        for (int i = 0; i < RavengardClass.values().length; i++) {
            final int iCopy = i;
            forceClassSubCommand.then(ClientCommands.literal(RavengardClass.values()[i].toString())
                    .executes(context -> setClass(context, iCopy)));
        }
        return forceClassSubCommand;
    }

    private static int executeDevTest(CommandContext<FabricClientCommandSource> context) {
        context.getSource().sendFeedback(Component.literal("WAAAA"));
        ArrayList<?> players = context.getArgument("players", ArrayList.class);
        if (players.size() != 1) {
            context.getSource().sendError(Component.literal("Expected exactly one target!"));
            return -1;
        }
        if (players.getFirst() instanceof Player) {
            context.getSource().sendError(Component.literal("Expected a player!"));
            return -1;
        }
        Player player = (Player) players.getFirst();
        Optional<RavengardClass> ravengardClass = Redgard.getClassOfPlayer(player);
        if (ravengardClass.isPresent())
            context.getSource().sendFeedback(Component.literal("Class: %s".formatted(ravengardClass.get().toString())));
        else
            context.getSource().sendFeedback(Component.literal("No Class found"));
        return Command.SINGLE_SUCCESS;
    }

    private static int toggleSlotIdRendering(CommandContext<FabricClientCommandSource> context) {
        try {
            renderSlotIds = BoolArgumentType.getBool(context, "enable");
        } catch (IllegalArgumentException _) {
            renderSlotIds = !renderSlotIds;
        }
        context.getSource().sendFeedback(REDGARD_DEBUG_CHAT_MESSAGE_PREFIX.get()
                .append((renderSlotIds ? "Enabled" : "Disabled") + " Slot ID Rendering."));
        return Command.SINGLE_SUCCESS;
    }

    private static int setForceIsOnRavengard(CommandContext<FabricClientCommandSource> context) {
        try {
            forceIsOnRavengard = BoolArgumentType.getBool(context, "enable");
        } catch (IllegalArgumentException _) {
            forceIsOnRavengard = !forceIsOnRavengard;
        }
        context.getSource().sendFeedback(REDGARD_DEBUG_CHAT_MESSAGE_PREFIX.get()
                .append((forceIsOnRavengard ? "Enabled" : "Disabled") + " forcing Redgard features on."));
        return Command.SINGLE_SUCCESS;
    }

    private static int setClass(CommandContext<FabricClientCommandSource> context, int i) {
        Redgard.forceSetSelectedClass(RavengardClass.values()[i]);
        context.getSource().sendFeedback(REDGARD_DEBUG_CHAT_MESSAGE_PREFIX.get()
                .append("Set Class to " + RavengardClass.values()[i].toString()));
        return Command.SINGLE_SUCCESS;
    }
}
