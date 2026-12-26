package de.redstonia.ravengard.config;

import dev.isxander.yacl3.config.v2.api.SerialEntry;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class RedgardConfig {
    @SerialEntry
    public boolean enableInventoryButtons = true;

    @SerialEntry
    public boolean layoutInventoryButtonsHorizontally = true;

    @SerialEntry
    public boolean displayDpsInItemTooltip = true;

    @SerialEntry
    public boolean displayStarrableUpgradesInItemTooltip = true;

    @SerialEntry
    public boolean displayTeammateUpgradesInItemTooltip = true;

    @SerialEntry
    public boolean enableBestStatHighlighter = true;

    @SerialEntry
    public Color bestStatHighlightColor = new Color(0x00, 0x00, 0xFF);

    @SerialEntry
    public Color bestStarrableHighlightColor = new Color(0xAA, 0x00, 0xAA);

    @SerialEntry
    public Color bestTeammateUpgradeHighlightColor = new Color(0x55, 0xFF, 0xFF);

    @SerialEntry
    public boolean enableCrownValueHighlighter = true;

    @SerialEntry
    public Color swapCrownsColor = new Color(0x00, 0xFF, 0x00);

    @SerialEntry
    public Color zeroCrownsColor = new Color(0xFF, 0xFF, 0x00);

    @SerialEntry
    public boolean enableConsumablesHighlighter = true;

    @SerialEntry
    public Color bestHealColor = new Color(0x88, 0x00, 0x00);

    @SerialEntry
    public Color healColor = new Color(0xFF, 0x00, 0x00);

    @SerialEntry
    public Color protectedItemColor = new Color(0xFF, 0xAA, 0x00);

    @SerialEntry
    public Set<UUID> protectedItemUUIDs = new HashSet<>();
}
