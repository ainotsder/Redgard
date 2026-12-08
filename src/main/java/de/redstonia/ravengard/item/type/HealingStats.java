package de.redstonia.ravengard.item.type;

public record HealingStats(int health, int duration) {

    //TODO: add a way for the player to define effectiveness or choose between different predefined models
    public double getHealingEffectiveness() {
        return (double) health / duration;
    }
}
