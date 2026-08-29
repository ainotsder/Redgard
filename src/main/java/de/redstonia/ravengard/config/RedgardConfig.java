package de.redstonia.ravengard.config;

import dev.isxander.yacl3.config.v2.api.SerialEntry;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RedgardConfig {

    @SerialEntry
    public boolean test = true;

    @SerialEntry
    public Color healColor = new Color(0xFF, 0x00, 0x00);
    @SerialEntry
    public Color bestHealColor = new Color(0x88, 0x00, 0x00);

    @SerialEntry
    public Color swapCrownsColor = new Color(0x00, 0xFF, 0x00);
    @SerialEntry
    public Color zeroCrownsColor = new Color(0xFF, 0xFF, 0x00);

    @SerialEntry
    public Color bestStatHighlightColor = new Color(0x00, 0x00, 0xFF);
}
