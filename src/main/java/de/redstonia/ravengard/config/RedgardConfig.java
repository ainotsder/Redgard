package de.redstonia.ravengard.config;

import dev.isxander.yacl3.config.v2.api.SerialEntry;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RedgardConfig {

    @SerialEntry
    public boolean test = true;

    public static Color healColor = new Color(0xFF, 0x00, 0x00);
    public static Color bestHealColor = new Color(0x88, 0x00, 0x00);

    public static Color swapCrownsColor = new Color(0x00, 0xFF, 0x00);
    public static Color zeroCrownsColor = new Color(0xFF, 0xFF, 0x00);

    public static Color bestStatHighlightColor = new Color(0x00, 0x00, 0xFF);
}
