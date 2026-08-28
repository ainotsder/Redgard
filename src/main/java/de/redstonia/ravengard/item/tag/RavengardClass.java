package de.redstonia.ravengard.item.tag;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.google.common.collect.ImmutableSet;

public enum RavengardClass {
	ASSASSIN('\ue200'),
	HUNTER('\ue221'),
	KNIGHT('\ue210'),
	MAGE('\0'), //Still unsure if they use mage or sorcerer as the name
	SHAMAN('\0'),
	WARRIOR('\ue21e');

	
	public final char texturepackSymbol;
	RavengardClass(char textturepackSymbol) {
		this.texturepackSymbol = textturepackSymbol;
	}

	public static final Set<RavengardClass> setOfAllClasses;
	private static final Map<Character, RavengardClass> prefixToAttributeMap = new HashMap<>();
	static {
		for(var clazz : values())
			prefixToAttributeMap.put(clazz.texturepackSymbol, clazz);
		setOfAllClasses = ImmutableSet.copyOf(values());
	}
	
	
	public static RavengardClass getFromTexturepackSymbol(char texturepackSymbol) {
		return prefixToAttributeMap.get(texturepackSymbol);
	}
}
