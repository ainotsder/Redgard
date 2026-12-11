package de.redstonia.ravengard.item.tag;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.google.common.collect.ImmutableSet;

public enum RavengardClass {
	ASSASSIN('\uE200', '\uE225'),
	HUNTER('\uE221', '\uE227'),
	KNIGHT('\uE210', '\uE226'),
	SHAMAN('\0'/*unknown*/, '\uE22A'),
	SORCERER('\uF23D', '\uE229'),
	WARRIOR('\uE21E', '\uE228'),
	NONE('\0', '\0');


	public final char itemTagSymbol;
	public final char playerPrefix;
	RavengardClass(char itemTagSymbol, char playerPrefix) {
		this.itemTagSymbol = itemTagSymbol;
		this.playerPrefix = playerPrefix;
	}

	public static final Set<RavengardClass> setOfAllClasses;
	private static final Map<Character, RavengardClass> itemTagToRavengardClass = new HashMap<>();
	private static final Map<Character, RavengardClass> playerPrefixToRavengardClass = new HashMap<>();
	static {
		for(var clazz : values()) {
			if (clazz == NONE) continue;
			itemTagToRavengardClass.put(clazz.itemTagSymbol, clazz);
			playerPrefixToRavengardClass.put(clazz.playerPrefix, clazz);
		}
		setOfAllClasses = ImmutableSet.copyOf(values());
	}


	public static RavengardClass getFromItemTagSymbol(char itemTagSymbol) {
		return itemTagToRavengardClass.get(itemTagSymbol);
	}
	public static RavengardClass getFromPlayerPrefixSymbol(char playerPrefixSymbol) {
		return playerPrefixToRavengardClass.get(playerPrefixSymbol);
	}
}
