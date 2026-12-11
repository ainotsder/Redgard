package de.redstonia.ravengard.item.attribute;

import java.util.HashMap;
import java.util.Map;

public enum RavengardAttribute {
    ATTACK_DAMAGE('\ue22f'),
    ATTACK_DAMAGE_RANGED('\ue230'),
    ATTACK_SPEED('\ue233'),
    DEFENSE('\ue231'),
    ABILITY_COOLDOWN_REDUCTION('\ue22e'),
    REMAINING_USAGES('\u231a'),
    STAMINA_REGEN('\ue234'),
    QUIVER_SIZE('\ue232');

    public final char prefixSymbol;

    RavengardAttribute(char prefixSymbol) {
        this.prefixSymbol = prefixSymbol;
    }

    private static final Map<Character, RavengardAttribute> prefixToAttributeMap = new HashMap<>();

    static {
        for (var attribute : values())
            prefixToAttributeMap.put(attribute.prefixSymbol, attribute);
    }

    public static RavengardAttribute getFromPrefixSymbol(char prefixSymbol) {
        return prefixToAttributeMap.get(prefixSymbol);
    }
}
