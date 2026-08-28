package de.redstonia.ravengard.item.tag;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.google.common.collect.ImmutableSet;

public enum RavengardClass {
	ASSASSIN('\uE200', '\uE225'),
	HUNTER('\uE221', '\uE227'),
	KNIGHT('\uE210', '\uE226'),
	SORCERER('\uF23D', '\uE229'),
	SHAMAN('\0'/*unknown*/, '\uE22A'),
	WARRIOR('\uE21E', '\uE228');


	public final char itemTagSymbol;
	public final char playerPrefix;
	RavengardClass(char itemTagSymbol, char playerPrefix) {
		this.itemTagSymbol = itemTagSymbol;
		this.playerPrefix = playerPrefix;
	}

	public static final Set<RavengardClass> setOfAllClasses;
	private static final Map<Character, RavengardClass> prefixToAttributeMap = new HashMap<>();
	static {
		for(var clazz : values())
			prefixToAttributeMap.put(clazz.itemTagSymbol, clazz);
		setOfAllClasses = ImmutableSet.copyOf(values());
	}
	
	
	public static RavengardClass getFromItemTagSymbol(char itemTagSymbol) {
		return prefixToAttributeMap.get(itemTagSymbol);
	}
}
