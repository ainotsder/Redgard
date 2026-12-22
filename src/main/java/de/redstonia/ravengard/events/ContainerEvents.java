package de.redstonia.ravengard.events;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class ContainerEvents {

    public static final Event<ContainerChange> ON_CONTAINER_CHANGE = EventFactory.createArrayBacked(ContainerChange.class, callbacks -> (menu, inventory, title) -> {
        for (ContainerChange event : callbacks) {
            event.onContainerChange(menu, inventory, title);
        }
    });

    public static final Event<ContainerUpdate> ON_CONTAINER_UPDATE = EventFactory.createArrayBacked(ContainerUpdate.class, callbacks -> () -> {
        for (ContainerUpdate event : callbacks) {
            event.onContainerUpdate();
        }
    });

    @FunctionalInterface
    public interface ContainerChange {
        void onContainerChange(AbstractContainerMenu menu, Inventory inventory, Component title);
    }

    @FunctionalInterface
    public interface ContainerUpdate {
        void onContainerUpdate();
    }
}
