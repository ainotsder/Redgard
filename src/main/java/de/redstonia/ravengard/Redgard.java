package de.redstonia.ravengard;

import de.redstonia.ravengard.commands.ConfigCommand;
import de.redstonia.ravengard.commands.ForceSelectClassCommand;
import de.redstonia.ravengard.config.RedgardConfig;
import de.redstonia.ravengard.config.RedgardConfigManager;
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

public class Redgard implements ClientModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger("redgard");
    public static final Minecraft CLIENT = Minecraft.getInstance();
    public static final RedgardConfig CONFIG = RedgardConfigManager.initInstance();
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
        ConfigCommand.register(dispatcher, registryAccess);
        DevTestCommand.register(dispatcher, registryAccess);
        ForceSelectClassCommand.register(dispatcher, registryAccess);
    }

    public static void forceSetSelectedClass(RavengardClass clazz) {
        forcedClass = clazz;
    }

    private static RavengardClass getSelectedClassThroughPrefix() {
        if (CLIENT.player == null)
            return null;
        var team = CLIENT.player.getTeam();
        if (team == null)
            return null;
		var teamPrefix = team.getPlayerPrefix().getString().strip();
		if(teamPrefix.isEmpty())
			return null;
		return RavengardClass.getFromPlayerPrefixSymbol(teamPrefix.charAt(0));
    }

    public static RavengardClass getSelectedClass() {
        var selected = getSelectedClassThroughPrefix();
        if (forcedClass != null)
            return forcedClass;
        if (selected != null)
            return selected;
        return RavengardClass.ASSASSIN;
    }

    public static boolean isInsideRavengard() {
		return getSelectedClassThroughPrefix() != null;
    }

}
