package de.redstonia.ravengard.item.tag;

import java.util.HashMap;
import java.util.Map;

public enum Rarity {
	//T is for TODO
	DUMMY('\0'),
	COMMON('\ue203'),
	UNCOMMON('\ue21c'),
	RARE('\ue218'),
	EPIC('\ue208'),
	LEGENDARY('\ue211'),
	
	//Whilst in the game they do not seem to have a specific rarity tag right now
	ULTIMATE('\0'),
	ADMIN('\0');
	
	public final char texturepackChar;
	Rarity(char texturepackChar) {
		this.texturepackChar = texturepackChar;
	}
	
	
	private static final Map<Character, Rarity> texturepackCharToEnum;
	static {
		texturepackCharToEnum = new HashMap<>();
		for(var rarity : values()) {
			texturepackCharToEnum.put(rarity.texturepackChar, rarity);
		}
	}
	public static Rarity getFromTexturepackSymbol(char c) {
		return texturepackCharToEnum.get(c);
	}
}
