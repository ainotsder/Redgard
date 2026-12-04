package de.redstonia.ravengard.item.type;

public interface Weapon extends RavengardItem {

    float getDamage();

    float getAttackSpeed();

    default float getDps() {
        return getDamage() * getAttackSpeed();
    }
}
