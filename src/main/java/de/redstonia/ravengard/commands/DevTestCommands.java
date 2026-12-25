package de.redstonia.ravengard.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import de.redstonia.ravengard.item.type.RavengardItem;
import de.redstonia.ravengard.team.Players;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.*;

import static de.redstonia.ravengard.Redgard.CLIENT;
import static de.redstonia.ravengard.Redgard.REDGARD_DEBUG_CHAT_MESSAGE_PREFIX;

public class DevTestCommands {
    public static boolean forceIsOnRavengard = false;
    public static boolean renderSlotIds = false;
    public static boolean renderContainerInfo = false;
    public static boolean showParserExceptions = false;

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        var headCategory = ClientCommands.literal("redgard");

        var debugCategory = ClientCommands.literal("debug");
        var devtestCommand = ClientCommands.literal("devtest").
                executes(DevTestCommands::executeDevTest);
        var forceIsOnRavengardCommand = ClientCommands.literal("forceIsOnRavengard")
                .executes(DevTestCommands::setForceIsOnRavengard)
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::setForceIsOnRavengard));
        var toggleSlotIdRenderingCommand = ClientCommands.literal("toggleSlotIdRendering")
                .executes(DevTestCommands::toggleSlotIdRendering)
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::toggleSlotIdRendering));
        var toggleContainerInfoRenderingCommand = ClientCommands.literal("toggleContainerInfoRendering")
                .executes(DevTestCommands::toggleContainerInfoRendering)
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::toggleContainerInfoRendering));
        var forceSelectClassSCommand = getForceSelectClassSubCommand();
        var printInventory = ClientCommands.literal("printInventory")
                .executes(DevTestCommands::printInventory);
        var parseHandItem = ClientCommands.literal("parseHandItem")
                .executes(DevTestCommands::parseHandItem);
        var toggleShowParserExceptions = ClientCommands.literal("showParserExceptions")
                .executes(DevTestCommands::toggleShowParserExceptions)
                .then(ClientCommands.argument("enable", BoolArgumentType.bool())
                        .executes(DevTestCommands::toggleShowParserExceptions));
        var listTeamPlayers = ClientCommands.literal("listTeamPlayers")
                .requires(_ -> FabricLoader.getInstance().isDevelopmentEnvironment())
                .executes(DevTestCommands::listTeamPlayers);
        var listNearbyPlayers = ClientCommands.literal("listNearbyPlayers")
                .requires(_ -> FabricLoader.getInstance().isDevelopmentEnvironment())
                .executes(DevTestCommands::listNearbyPlayers);

        debugCategory.then(devtestCommand);
        debugCategory.then(forceIsOnRavengardCommand);
        debugCategory.then(forceSelectClassSCommand);
        debugCategory.then(toggleSlotIdRenderingCommand);
        debugCategory.then(toggleContainerInfoRenderingCommand);
        debugCategory.then(printInventory);
        debugCategory.then(parseHandItem);
        debugCategory.then(toggleShowParserExceptions);
        debugCategory.then(listTeamPlayers);
        debugCategory.then(listNearbyPlayers);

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
        context.getSource().sendFeedback(Component.literal(String.valueOf(Redgard.isInDungeon())));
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

    private static int toggleContainerInfoRendering(CommandContext<FabricClientCommandSource> context) {
        try {
            renderContainerInfo = BoolArgumentType.getBool(context, "enable");
        } catch (IllegalArgumentException _) {
            renderContainerInfo = !renderContainerInfo;
        }
        context.getSource().sendFeedback(REDGARD_DEBUG_CHAT_MESSAGE_PREFIX.get()
                .append((renderContainerInfo ? "Enabled" : "Disabled") + " Container Info Rendering."));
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

    private static int printInventory(CommandContext<FabricClientCommandSource> context) {
        for (Slot slot : context.getSource().getPlayer().containerMenu.slots) {
            if (!slot.hasItem())
                continue;
            context.getSource().sendFeedback(Component.literal(RavengardItem.getOfOrDummy(slot.getItem()).toString()));
        }
        return Command.SINGLE_SUCCESS;
    }

    private static int toggleShowParserExceptions(CommandContext<FabricClientCommandSource> context) {
        try {
            showParserExceptions = BoolArgumentType.getBool(context, "enable");
        } catch (IllegalArgumentException _) {
            showParserExceptions = !showParserExceptions;
        }
        context.getSource().sendFeedback(REDGARD_DEBUG_CHAT_MESSAGE_PREFIX.get()
                .append((showParserExceptions ? "Enabled" : "Disabled") + " item parser exception display."));
        return Command.SINGLE_SUCCESS;
    }

    private static int parseHandItem(CommandContext<FabricClientCommandSource> context) {
        ItemStack item = context.getSource().getPlayer().getActiveItem();
        context.getSource().sendFeedback(Component.literal(RavengardItem.getOfOrDummy(item).toString()));
        return Command.SINGLE_SUCCESS;
    }

    private static int listTeamPlayers(CommandContext<FabricClientCommandSource> context) {
        context.getSource().sendFeedback(Component.literal(Players.getTeamPlayers().toString()));
        return Command.SINGLE_SUCCESS;
    }

    private static int listNearbyPlayers(CommandContext<FabricClientCommandSource> context) {
        context.getSource().sendFeedback(Component.literal(Players.getNearbyPlayers().toString()));
        return Command.SINGLE_SUCCESS;
    }
}
