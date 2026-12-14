package de.redstonia.ravengard.item.tag;

import java.util.HashMap;
import java.util.Map;

public enum ItemType {
	CONSUMABLE(ItemCategory.CONSUMABLES, '\ue205'),

	MISC(ItemCategory.MISC, '\ue224'),

	CRAFTING(ItemCategory.MATERIALS, '\uf253'),
	TRINKET(ItemCategory.MATERIALS, '\ue21b'),
	
	HELMET(ItemCategory.COSMETIC, '\ue20f'),
	CHESTPLATE(ItemCategory.ARMOR, '\ue202'),
	LEGGINGS(ItemCategory.ARMOR, '\ue212'),
	BOOTS(ItemCategory.ARMOR, '\ue209'),
	SHIELD(ItemCategory.ARMOR, '\ue219'),
	
	BELT(ItemCategory.ACCESSORIES, '\ue22c'),
	EARRING(ItemCategory.ACCESSORIES, '\ue22b'),
	NECKLACE(ItemCategory.ACCESSORIES, '\ue216'),
	RING(ItemCategory.ACCESSORIES, '\ue22d'),
	
	BOW(ItemCategory.WEAPONS, '\ue201'),
	CLAW(ItemCategory.WEAPONS, '\uf232'),
	CROSSBOW(ItemCategory.WEAPONS, '\ue206'),
	DAGGER(ItemCategory.WEAPONS, '\ue207'),
	GREATAXE(ItemCategory.WEAPONS, '\ue20b'),
	GREATSWORD(ItemCategory.WEAPONS, '\ue20c'),
	HALBERD(ItemCategory.WEAPONS, '\ue20d'),
	HAMMER(ItemCategory.WEAPONS, '\ue20e'),
	KNIFE(ItemCategory.WEAPONS, '\ue222'),
	MACE(ItemCategory.WEAPONS, '\ue213'),
	MAGIC_SWORD(ItemCategory.WEAPONS, '\uf233'),
	ORB(ItemCategory.WEAPONS, '\uf234'),
	SCEPTRE(ItemCategory.WEAPONS, '\uf235'),
	SPELLBOOK(ItemCategory.WEAPONS, '\uf236'),
	STAFF(ItemCategory.WEAPONS, '\uf237'),
	SWORD(ItemCategory.WEAPONS, '\ue21a');
	
	public final ItemCategory category;
	public final char texturepackSymbol;
	ItemType(ItemCategory category, char texturepackSymbol) {
		this.category = category;
		this.texturepackSymbol = texturepackSymbol;
	}
	
	private static final Map<Character, ItemType> prefixToAttributeMap = new HashMap<>();
	static {
		for(var type : values())
			prefixToAttributeMap.put(type.texturepackSymbol, type);
	}
	
	public static ItemType getFromTexturepackSymbol(char texturepackSymbol) {
		return prefixToAttributeMap.get(texturepackSymbol);
	}
}
