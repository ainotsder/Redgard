package de.redstonia.ravengard;

import de.redstonia.ravengard.commands.ConfigCommand;
import de.redstonia.ravengard.config.RedgardConfig;
import de.redstonia.ravengard.config.RedgardConfigManager;
import de.redstonia.ravengard.highlighting.SlotHighlighterManager;
import de.redstonia.ravengard.inventory.ItemEvaluation;
import de.redstonia.ravengard.inventory.ItemTooltips;
import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.scores.PlayerTeam;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mojang.brigadier.CommandDispatcher;

import de.redstonia.ravengard.commands.DevTestCommands;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;

import java.util.Optional;
import java.util.function.Supplier;

public class Redgard implements ClientModInitializer {
    public static final String MOD_ID = "redgard";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final Minecraft CLIENT = Minecraft.getInstance();
    public static final RedgardConfig CONFIG = RedgardConfigManager.initInstance();
    public static final Supplier<MutableComponent> REDGARD_CHAT_MESSAGE_PREFIX = () -> Component.empty()
            .append(createTextGradient("[Redgard]: ", TextColor.RED.getValue(), TextColor.DARK_RED.getValue()));
    public static final Supplier<MutableComponent> REDGARD_DEBUG_CHAT_MESSAGE_PREFIX = () -> Component.empty()
            .append(createTextGradient("[Redgard Debug]: ", TextColor.RED.getValue(), TextColor.DARK_RED.getValue()));

    private static RavengardClass forcedClass = null;

    @Override
    public void onInitializeClient() {
        LOGGER.debug("Starting Redgard");
        RavengardContainerMenu.init();
        ItemEvaluation.init();
        SlotHighlighterManager.init();
        ItemTooltips.init();
        CustomKeys.init();
        ClientCommandRegistrationCallback.EVENT.register(this::registerCommands);
        LOGGER.info("Redgard initialized!");
    }

    private void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        ConfigCommand.register(dispatcher, registryAccess);
        DevTestCommands.register(dispatcher, registryAccess);
    }

    public static void forceSetSelectedClass(RavengardClass clazz) {
        forcedClass = clazz;
    }

    public static Optional<RavengardClass> getClassOfPlayer(@Nullable Player player) {
        PlayerTeam team;
        if(player == null || (team = player.getTeam()) == null)
            return Optional.empty();

        var teamPrefix = team.getPlayerPrefix().getString().strip();
        if(teamPrefix.isEmpty())
            return Optional.empty();

        return Optional.ofNullable(RavengardClass.getFromPlayerPrefixSymbol(teamPrefix.charAt(0)));
    }

    public static RavengardClass getSelectedClass() {
        var selected = getClassOfPlayer(CLIENT.player);
        if (forcedClass != null)
            return forcedClass;
        return selected.orElse(RavengardClass.NONE);
    }

    public static boolean isInsideRavengard() {
        if (DevTestCommands.forceIsOnRavengard)
            return true;
		return getClassOfPlayer(CLIENT.player).isPresent();
    }

    public static boolean isInDungeon() {
        if (!isInsideRavengard() || CLIENT.player == null)
            return false;
        return CLIENT.player.getInventory().getItem(8).getItem().equals(Items.COMPASS);
    }

    public static Component createTextGradient(String text, int startColor, int endColor) {
        MutableComponent component = Component.empty();
        for (int i = 0; i < text.length(); i++) {
            component.append(Component.literal(String.valueOf(text.charAt(i))).withColor(
                    ARGB.linearLerp( (i + 1.0f) / text.length(), startColor, endColor)
            ));
        }
        return component;
    }

    public static void sendClientMessage(String message) {
        sendClientMessage(Component.translatable(message));
    }

    public static void sendClientMessage(Component message) {
        if (CLIENT.player != null)
            CLIENT.player.sendSystemMessage(REDGARD_CHAT_MESSAGE_PREFIX.get().append(message));
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
