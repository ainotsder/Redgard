package de.redstonia.ravengard.item.type;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import de.redstonia.ravengard.item.NotARavengardItemException;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import de.redstonia.ravengard.item.tag.ItemCategory;
import de.redstonia.ravengard.item.tag.ItemType;
import de.redstonia.ravengard.item.tag.Rarity;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemLore;
import org.apache.commons.lang3.math.NumberUtils;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RavengardItemImpl implements RavengardItem {
    private static final Pattern CROWN_PATTERN = Pattern.compile("^[^.\\d\\s](\\d+) Crowns?");

    protected final ItemType itemType;
    protected final Rarity rarity;
    protected final UUID uuid;
    protected final int crownValue;
    protected final Set<RavengardClass> classes;
    protected final Map<RavengardAttribute, RavengardAttributeInstance> attributes;
    protected final ItemStack itemStack;

    protected RavengardItemImpl(ItemType itemType, Rarity rarity, UUID uuid, int crownValue, Set<RavengardClass> classes, Map<RavengardAttribute, RavengardAttributeInstance> attributes, ItemStack itemStack) {
        this.itemType = itemType;
        this.rarity = rarity;
        this.uuid = uuid;
        this.crownValue = crownValue;
        this.classes = classes;
        this.attributes = attributes;
        this.itemStack = itemStack;
    }

    protected RavengardItemImpl(ItemStack itemStack) throws NotARavengardItemException {
        List<Component> loreLines = getItemLore(itemStack);
        this.itemType = parseType(loreLines);
        this.rarity = parseRarity(loreLines);
        this.uuid = parseUUID(itemStack);
        this.crownValue = parseCrownValue(loreLines);
        this.classes = parseClasses(loreLines);
        this.attributes = parseAttributes(loreLines);
        this.itemStack = itemStack;
    }

    public static RavengardItem getOf(ItemStack itemStack) throws NotARavengardItemException {
        ItemType type = parseTypeFromLore(getItemLore(itemStack));
        return switch (type) {
            case SWORD, GREATSWORD, GREATAXE, DAGGER, KNIFE, MACE, HALBERD, HAMMER, CLAW, MAGIC_SWORD, SCEPTRE -> new MeleeWeapon(itemStack);
            case BOW, CROSSBOW, ORB, STAFF, SPELLBOOK -> new RangedWeapon(itemStack);
            case CHESTPLATE, LEGGINGS, BOOTS -> new ArmorPiece(itemStack);
            case SHIELD -> new Shield(itemStack);
            case BELT, EARRING, NECKLACE, RING -> new Accessory(itemStack);
            case CONSUMABLE -> new Consumable(itemStack);
            case MISC, TRINKET, CRAFTING -> new Misc(itemStack);
            case HELMET -> new Cosmetic(itemStack);
            default -> new RavengardItemImpl(itemStack);
        };
    }

    public static RavengardItem getOfOrDummy(ItemStack itemStack) {
        try {
            return getOf(itemStack);
        } catch (NotARavengardItemException e) {
            return new RavengardItemImpl(ItemType.MISC, Rarity.DUMMY, null, -1, Set.of(), Map.of(), itemStack);
        }
    }

    protected static List<Component> getItemLore(ItemStack itemStack) throws NotARavengardItemException {
        ItemLore lore = Objects.requireNonNullElse(itemStack.get(DataComponents.LORE), new ItemLore(List.of()));
        List<Component> loreLines = lore.lines();
        if (loreLines.isEmpty())
            throw new NotARavengardItemException("Item without lore is most likely not a Ravengard item");
        return loreLines;
    }

    protected static ItemType parseTypeFromLore(List<Component> lore) throws NotARavengardItemException {
        for (Component line : lore) {
            String typeTagLine = line.getString();
            if (typeTagLine.length() < 3)
                continue;
            ItemType itemType = ItemType.getFromTexturepackSymbol(typeTagLine.charAt(2));
            if (itemType != null)
                return itemType;
        }
        throw new NotARavengardItemException("No item type found");
    }

    protected ItemType parseType(List<Component> lore) throws NotARavengardItemException {
        return parseTypeFromLore(lore);
    }

    protected Rarity parseRarity(List<Component> lore) throws NotARavengardItemException {
        for (Component line : lore) {
            String rarityLine = line.getString();
            if (rarityLine.isEmpty())
                continue;
            Rarity rarity = Rarity.getFromTexturepackSymbol(rarityLine.charAt(0));
            if (rarity != null)
                return rarity;
        }
        throw new NotARavengardItemException("No item rarity found");
    }

    protected UUID parseUUID(ItemStack itemStack) {
        try {
            CustomData customData = itemStack.get(DataComponents.CUSTOM_DATA);
            String uuid = customData.copyTag().get("uuid").asString().get();
            return UUID.fromString(uuid);
        } catch (IllegalArgumentException | NoSuchElementException | NullPointerException e) {
            return null;
        }
    }

    protected Set<RavengardClass> parseClasses(List<Component> lore) {
        Set<RavengardClass> classes = new HashSet<>();
        for (Component line : lore.reversed()) {
            for (char classChar : line.getString().toCharArray()) {
                RavengardClass clazz = RavengardClass.getFromItemTagSymbol(classChar);
                if (clazz == null)
                    continue;
                classes.add(clazz);
            }
            if (!classes.isEmpty())
                return classes;
        }
        return RavengardClass.setOfAllClasses;
    }

    protected int parseCrownValue(List<Component> lore) {
        for (Component line : lore.reversed()) {
            Matcher matcher = CROWN_PATTERN.matcher(line.getString());
            if (matcher.find())
                return NumberUtils.toInt(matcher.group(1), 0);
        }
        return 0;
    }

    protected Map<RavengardAttribute, RavengardAttributeInstance> parseAttributes(List<Component> lore) {
        Map<RavengardAttribute, RavengardAttributeInstance> attributes = new HashMap<>();
        for (Component loreLine : lore) {
            RavengardAttributeInstance parsed = RavengardAttributeInstance.parseFromItemLoreLine(loreLine.getString());
            if (parsed == null || attributes.containsKey(parsed.type())) //TODO Quick fix for duplicate attributes, find a way to handle additive and multiplicative attributes separately properly!
                continue;
            attributes.put(parsed.type(), parsed);
        }
        return attributes;
    }

    @Override
    public String toString() {
        return  "RavengardItem(" +
                "rarity = " + this.rarity + ", " +
                "itemType = " + this.itemType + ", " +
                "uuid = " + (hasUUID() ? this.uuid : "None") + ", " +
                "attributes = " + this.attributes.values() + ", " +
                "crowns = " + this.crownValue + ", " +
                "classes = " + this.classes +
                ")";
    }

    @Override
    public Rarity getRarity() {
        return rarity;
    }

    @Override
    public ItemType getItemType() {
        return itemType;
    }

    @Override
    public ItemCategory getItemCategory() {
        return itemType.category;
    }

    @Override
    public boolean hasUUID() {
        return uuid != null;
    }

    @Override
    public UUID getUUID() {
        return uuid;
    }

    @Override
    public int getCrownValue() {
        return crownValue;
    }

    @Override
    public Set<RavengardClass> getClasses() {
        return ImmutableSet.copyOf(classes);
    }

    @Override
    public Map<RavengardAttribute, RavengardAttributeInstance> getAttributes() {
        return ImmutableMap.copyOf(attributes);
    }

    @Override
    public ItemStack getItemStack() {
        return itemStack;
    }

    @Override
    public boolean isDummy() {
        return Rarity.DUMMY.equals(this.rarity);
    }

    @Override
    public boolean isBlueprint() {
        try {
            return getItemLore(itemStack).getFirst().getString().contains("Blueprint");
        } catch (NotARavengardItemException _) {
            return false;
        }
    }

    @Override
    public boolean isFor(RavengardClass clazz) {
        return this.classes.contains(clazz);
    }

    @Override
    public boolean isOf(ItemCategory category) {
        return this.itemType.category.equals(category);
    }

    @Override
    public boolean isOf(ItemType type) {
        return this.itemType.equals(type);
    }
}
