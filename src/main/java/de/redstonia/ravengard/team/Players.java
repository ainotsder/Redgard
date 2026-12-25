package de.redstonia.ravengard.team;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;
import java.util.stream.Stream;

import static de.redstonia.ravengard.Redgard.CLIENT;

public class Players {
    private static final int NEARBY_PLAYERS_MAX_DISTANCE = 4;

    private static List<AbstractClientPlayer> getPlayers() {
        List<AbstractClientPlayer> players = CLIENT.level.players();
        players.remove(CLIENT.player);
        return players;
    }

    public static List<RavengardPlayer> getTeamPlayers() {
        return getPlayers().stream()
                .filter(LivingEntity::isCurrentlyGlowing)
                .map(player -> new RavengardPlayer(player, true))
                .toList();
    }

    @Deprecated
    public static List<RavengardPlayer> getNearbyPlayers() {
        return getPlayers().stream()
                .filter(player ->
                        player.position().distanceTo(CLIENT.player.position()) < NEARBY_PLAYERS_MAX_DISTANCE &&
                        !player.isCurrentlyGlowing() &&
                        !player.isInvisible()
                )
                .map(player -> new RavengardPlayer(player, false))
                .toList();
    }

    @Deprecated
    public static List<RavengardPlayer> getTeamAndNearbyPlayers() {
        return Stream.concat(Players.getTeamPlayers().stream(), Players.getNearbyPlayers().stream()).toList();
    }
}
