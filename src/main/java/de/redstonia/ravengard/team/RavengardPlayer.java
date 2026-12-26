package de.redstonia.ravengard.team;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;

public class RavengardPlayer {
    private final AbstractClientPlayer player;
    private final RavengardClass clazz;
    private final boolean isTeammate;

    public RavengardPlayer(AbstractClientPlayer player, boolean isTeammate) {
        this.player = player;
        this.clazz = Redgard.getClassOfPlayer(player).orElse(RavengardClass.NONE);
        this.isTeammate = isTeammate;
    }

    public AbstractClientPlayer getPlayer() {
        return player;
    }

    public String getName() {
        return player.getPlainTextName();
    }

    public Component getNameComponent() {
        return Component.literal(getName()).withColor(isTeammate() ? TextColor.AQUA : TextColor.RED);
    }

    public RavengardClass getSelectedClass() {
        return clazz;
    }

    public boolean isOf(RavengardClass clazz) {
        return this.clazz == clazz;
    }

    public boolean isTeammate() {
        return isTeammate;
    }

    public List<RavengardItem> getEquippedItems() {
        return List.of(getMainhandItem(), getChestplateItem(), getLeggingsItem(), getBootsItem(), getShieldItem());
    }

    public RavengardItem getMainhandItem() {
        return RavengardItem.getOfOrDummy(player.getItemBySlot(EquipmentSlot.MAINHAND));
    }

    public RavengardItem getHelmetItem() {
        return RavengardItem.getOfOrDummy(player.getItemBySlot(EquipmentSlot.HEAD));
    }

    public RavengardItem getChestplateItem() {
        return RavengardItem.getOfOrDummy(player.getItemBySlot(EquipmentSlot.CHEST));
    }

    public RavengardItem getLeggingsItem() {
        return RavengardItem.getOfOrDummy(player.getItemBySlot(EquipmentSlot.LEGS));
    }

    public RavengardItem getBootsItem() {
        return RavengardItem.getOfOrDummy(player.getItemBySlot(EquipmentSlot.FEET));
    }

    public RavengardItem getShieldItem() {
        return RavengardItem.getOfOrDummy(player.getItemBySlot(EquipmentSlot.OFFHAND));
    }

    @Override
    public String toString() {
        return  "RavengardPlayer(" +
                "player = " + getName() + ", " +
                "class = " + getSelectedClass() + ", " +
                "equipment = " + getEquippedItems().stream().filter(item -> !item.isDummy())
                        .map(item -> item.getItemStack().getDisplayName().getString()).toList() +
                ")";
    }
}
