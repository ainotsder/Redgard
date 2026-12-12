package de.redstonia.ravengard.events;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

public class RavengardEvents {

    public static final Event<DungeonStart> ON_DUNGEON_START = EventFactory.createArrayBacked(DungeonStart.class, callbacks -> () -> {
        for (DungeonStart event : callbacks) {
            event.onDungeonStart();
        }
    });

    public static final Event<DungeonEnd> ON_DUNGEON_END = EventFactory.createArrayBacked(DungeonEnd.class, callbacks -> () -> {
        for (DungeonEnd event : callbacks) {
            event.onDungeonEnd();
        }
    });

    public static final Event<PlayerDeath> ON_PLAYER_DEATH = EventFactory.createArrayBacked(PlayerDeath.class, callbacks -> () -> {
        for (PlayerDeath event : callbacks) {
            event.onPlayerDeath();
        }
    });

    public static final Event<PlayerRevive> ON_PLAYER_REVIVE = EventFactory.createArrayBacked(PlayerRevive.class, callbacks -> () -> {
        for (PlayerRevive event : callbacks) {
            event.onPlayerRevive();
        }
    });

    public static final Event<TeammateDeath> ON_TEAMMATE_DEATH = EventFactory.createArrayBacked(TeammateDeath.class, callbacks -> () -> {
        for (TeammateDeath event : callbacks) {
            event.onTeammateDeath();
        }
    });

    public static final Event<TeammateRevive> ON_TEAMMATE_REVIVE = EventFactory.createArrayBacked(TeammateRevive.class, callbacks -> () -> {
        for (TeammateRevive event : callbacks) {
            event.onTeammateRevive();
        }
    });

    @FunctionalInterface
    public interface DungeonStart {
        void onDungeonStart();
    }

    @FunctionalInterface
    public interface DungeonEnd {
        void onDungeonEnd();
    }

    @FunctionalInterface
    public interface PlayerDeath {
        void onPlayerDeath();
    }

    @FunctionalInterface
    public interface PlayerRevive {
        void onPlayerRevive();
    }

    @FunctionalInterface
    public interface TeammateDeath {
        void onTeammateDeath();
    }

    @FunctionalInterface
    public interface TeammateRevive {
        void onTeammateRevive();
    }
}
