package de.redstonia.ravengard.item;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.redstonia.ravengard.item.attribute.RavengardAttributeOperation;
import de.redstonia.ravengard.item.tag.ItemCategory;
import de.redstonia.ravengard.item.type.HealingStats;
import org.apache.commons.lang3.math.NumberUtils;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;

import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.attribute.RavengardAttributeInstance;
import de.redstonia.ravengard.item.tag.ItemType;
import de.redstonia.ravengard.item.tag.Rarity;
import de.redstonia.ravengard.item.tag.RavengardClass;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class __RavengardItem__ {

    public final Rarity rarity;
    public final ItemType type;
    public final Map<RavengardAttribute, RavengardAttributeInstance> attributes;
    public final HealingStats healing;
    public final int crowns;
    public final Set<RavengardClass> classes;
    public final ItemStack mcStack;

    public __RavengardItem__(ItemStack mcStack) throws NotARavengardItemException {
        Rarity rarity;
        ItemType type;
        Map<RavengardAttribute, RavengardAttributeInstance> attributes;
        HealingStats healing;
        int crowns;
        Set<RavengardClass> classes;

        var lore = mcStack.get(DataComponents.LORE);
        assertNonNull(lore, "lore");

        var loreLines = lore.lines();
        if (loreLines.isEmpty())
            throw new NotARavengardItemException("Item doesen't have a any lore lines therefore it isn't a ravengard item");

        rarity = parseRarity(loreLines);
        assertNonNull(rarity, "rarity");

        type = parseType(loreLines);
        assertNonNull(type, "type");

        attributes = parseAttributes(loreLines);

        if (ItemType.CONSUMABLE.equals(type))
            healing = parseHealing(loreLines);
        else
            healing = null;

        crowns = parseCrowns(loreLines);

        classes = parseClasses(loreLines);
        if (classes.isEmpty())
            classes = RavengardClass.setOfAllClasses;


        this.rarity = rarity;
        this.type = type;
        this.attributes = ImmutableMap.copyOf(attributes);
        this.healing = healing;
        this.crowns = crowns;
        this.classes = ImmutableSet.copyOf(classes);
        this.mcStack = mcStack;
    }

    private __RavengardItem__(Rarity rarity, ItemType type, Map<RavengardAttribute, RavengardAttributeInstance> attributes, HealingStats healing, int crowns, Set<RavengardClass> classes, ItemStack mcStack) {
        this.rarity = rarity;
        this.type = type;
        this.attributes = attributes;
        this.healing = healing;
        this.crowns = crowns;
        this.classes = classes;
        this.mcStack = mcStack;
    }

    private Rarity parseRarity(List<Component> lore) {
        var typeTagLine = lore.getFirst().getString();
        if (typeTagLine.isEmpty())
            return null;
        return Rarity.getFromTexturepackSymbol(typeTagLine.charAt(0));
    }

    private ItemType parseType(List<Component> lore) {
        var typeTagLine = lore.getFirst().getString();
        if (typeTagLine.length() < 3)
            return null;
        return ItemType.getFromTexturepackSymbol(typeTagLine.charAt(2));
    }

    private Map<RavengardAttribute, RavengardAttributeInstance> parseAttributes(List<Component> lore) {
        Map<RavengardAttribute, RavengardAttributeInstance> attributes = new HashMap<>();
        for (var loreLine : lore) {
            var parsed = RavengardAttributeInstance.parseFromItemLoreLine(loreLine.getString());
            if (parsed == null)
                continue;
            attributes.put(parsed.type(), parsed);
        }
        return attributes;
    }

    private HealingStats parseHealing(List<Component> lore) {
        for (var loreLine : lore) {
            var healingLine = loreLine.getString().strip();
            if (healingLine.startsWith("Heals")) {
                var healingLineSplit = healingLine.split(" ");
                if (healingLineSplit.length != 6)
                    return null;

                var healing = NumberUtils.toInt(healingLineSplit[1].substring(1), -1);
                var duration = NumberUtils.toInt(healingLineSplit[4], -1);
                if (healing == -1 || duration == -1)
                    return null;
                return new HealingStats(healing, duration);
            }
        }
        return null;
    }

    private int parseCrowns(List<Component> lore) {
        for (int i = lore.size() - 1; i >= 0; i--) {
            var crownLine = lore.get(i).getString().strip();
            if (!crownLine.endsWith("Crowns"))
                continue;
            crownLine = crownLine.substring(2);//For whatever fucking reason the crown icon is 2 and not 1 char
            crownLine = crownLine.split(" ")[0];
            return NumberUtils.toInt(crownLine, 0);
        }
        return 0;
    }

    private Set<RavengardClass> parseClasses(List<Component> loreLines) {
        Set<RavengardClass> classes = new HashSet<>();
        var classLine = loreLines.getLast().getString();
        if(classLine.startsWith("Click to") && loreLines.size() >= 3)
            classLine = loreLines.get(loreLines.size()-3).getString();
        for (char classChar : classLine.toCharArray()) {
            var clazz = RavengardClass.getFromItemTagSymbol(classChar);
            if (clazz == null)
                continue;
            classes.add(clazz);
        }
        return classes;
    }

    private void assertNonNull(Object o, String missing) throws NotARavengardItemException {
        if (o == null)
            throw new NotARavengardItemException("Item doesen't have a " + missing + " therefore it isn't a ravengard item");
    }

    public boolean isHealing() {
        return this.healing != null;
    }

    public boolean isDummy() {
        return Rarity.DUMMY.equals(this.rarity);
    }

    public String toString() {
        return "RavengardItem(" +
                "rarity = " + rarity + ", " +
                "type = " + type + ", " +
                "attributes = " + attributes.values() + ", " +
                "healing = " + healing + ", " +
                "crowns = " + crowns + ", " +
                "classes = " + classes +
                ")";
    }

    public static __RavengardItem__ getOfOrDummy(ItemStack stack) {
        try {
            return new __RavengardItem__(stack);
        } catch (NotARavengardItemException e) {
            return new __RavengardItem__(Rarity.DUMMY, ItemType.MISC, Map.of(), null, -1, Set.of(), stack);
        }
    }

    public boolean isFor(RavengardClass clazz) {
        return this.classes.contains(clazz);
    }

    public boolean isOf(ItemCategory category) {
        return this.type.category.equals(category);
    }
    public boolean isOf(ItemType type) {
        return  this.type.equals(type);
    }

    public float getDamage() {
        var damage = attributes.get(RavengardAttribute.ATTACK_DAMAGE);
        if(damage == null)
            return 0;
        if (attributes.containsKey(RavengardAttribute.ATTACK_DAMAGE_RANGED)) {
            var rangedDamage = attributes.get(RavengardAttribute.ATTACK_DAMAGE_RANGED);
            if (damage.operation().equals(RavengardAttributeOperation.PERCENTAGE))
                return rangedDamage.value() * (1 + damage.value() / 100);
            return rangedDamage.value();
        }
        return damage.value();
    }
    public float getAttackSpeed() {
        var attackSpeed = attributes.get(RavengardAttribute.ATTACK_SPEED);
        if(attackSpeed == null)
            return 1;
        if(attackSpeed.value() == 0)
            return 1;
        return attackSpeed.value();
    }
    public float getDps() {
        return getDamage() * getAttackSpeed();
    }

    public float getDefense() {
        var defense = this.attributes.get(RavengardAttribute.DEFENSE);
        if(defense == null)
            return 0;
        return defense.value();
    }
}
