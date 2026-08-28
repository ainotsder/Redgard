package de.redstonia.ravengard.item;

public record HealingStats(int health, int duration) {

    //TODO: add a way for the player to define effectiveness or choose between different preddefined models
    public double getHealingEffectiveness() {
        return health - duration;
    }
}
