package de.redstonia.ravengard.team;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.tag.RavengardClass;
import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;

public class RavengardPlayer {
    private final AbstractClientPlayer player;
    private final RavengardClass clazz;

    public RavengardPlayer(AbstractClientPlayer player) {
        this.player = player;
        this.clazz = Redgard.getClassOfPlayer(player).orElse(RavengardClass.NONE);
    }

    public AbstractClientPlayer getPlayer() {
        return player;
    }

    public String getName() {
        return player.getPlainTextName();
    }

    public RavengardClass getSelectedClass() {
        return clazz;
    }

    public boolean isOf(RavengardClass clazz) {
        return this.clazz == clazz;
    }

    public List<RavengardItem> getEquippedItems() {
        return List.of(getHelmetItem(), getChestplateItem(), getLeggingsItem(), getBootsItem(), getShieldItem());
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
