package de.redstonia.ravengard.item.type;

public interface UsageLimited {

    boolean hasUsageLimit();

    int getRemainingUsages();
}
