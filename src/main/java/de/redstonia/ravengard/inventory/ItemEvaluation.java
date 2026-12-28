package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.events.ContainerEvents;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.tag.ItemType;
import de.redstonia.ravengard.item.tag.RavengardClass;
import de.redstonia.ravengard.item.type.*;
import de.redstonia.ravengard.team.Players;
import de.redstonia.ravengard.team.RavengardPlayer;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public class ItemEvaluation {
    private static Map<EquipmentSlots, RavengardSlot> bestEquipmentSlots;
    private static Map<EquipmentSlots, RavengardSlot> bestStarrableEquipmentUpgradeSlots;
    private static final Map<RavengardPlayer, Map<EquipmentSlots, RavengardSlot>> teammateEquipmentUpgradeSlots = new HashMap<>();

    private static final Comparator<RavengardSlot> weaponComparator = Comparator.comparing(
            slot -> ((Weapon) slot.item()).getDps());
    private static final Comparator<RavengardSlot> armorComparator = Comparator.comparing(
            slot -> ((Armor) slot.item()).getDefense());
    private static final Comparator<RavengardSlot> starrableWeaponComparator = Comparator.comparing(
            slot -> ((Weapon) slot.item()).getDps() / ((Starrable) slot.item()).getStatBoost());
    private static final Comparator<RavengardSlot> starrableArmorComparator = Comparator.comparing(
            slot -> ((Armor) slot.item()).getDefense() / ((Starrable) slot.item()).getStatBoost());

    private static final class AttributeComparator implements Comparator<RavengardSlot> {
        private final RavengardAttribute attribute;
        private final Comparator<RavengardSlot> comparator;

        AttributeComparator(RavengardAttribute attribute) {
            this.attribute = attribute;
            this.comparator = Comparator.comparing(slot -> slot.item().getAttributes().get(this.attribute).value());;
        }

        @Override
        public int compare(RavengardSlot slot1, RavengardSlot slot2) {
            return this.comparator.compare(slot1, slot2);
        }
    }

    private static final Comparator<RavengardSlot> staminaRegenAttributeComparator = new AttributeComparator(RavengardAttribute.STAMINA_REGEN);
    private static final Comparator<RavengardSlot> cooldownReductionAttributeComparator = new AttributeComparator(RavengardAttribute.ABILITY_COOLDOWN_REDUCTION);
    private static final Comparator<RavengardSlot> defenseAttributeComparator = new AttributeComparator(RavengardAttribute.DEFENSE);
    private static final Comparator<RavengardSlot> attackDamageAttributeComparator = new AttributeComparator(RavengardAttribute.ATTACK_DAMAGE);

    public static void init() {
        ContainerEvents.ON_CONTAINER_UPDATE.register(ItemEvaluation::updateItemEvaluation);
    }

    private synchronized static void updateItemEvaluation() {
        RavengardContainerMenu menu = RavengardContainerMenu.getContainerMenu();
        List<RavengardSlot> slots = menu.slots();
        RavengardClass selectedClass = InventoryButtons.getSelectedDisplayClass();
        bestEquipmentSlots = findBestEquipmentSlots(slots, selectedClass);
        bestStarrableEquipmentUpgradeSlots = findBestStarrableUpgrades(slots, selectedClass);
        teammateEquipmentUpgradeSlots.clear();
        for (RavengardPlayer player : Players.getTeamPlayers())
            teammateEquipmentUpgradeSlots.put(
                    player,
                    findPossibleEquipmentUpgradesFor(slots, player)
            );
    }

    private static class BestItemFinder {
        private final Predicate<RavengardSlot> filter;
        private final Comparator<RavengardSlot> comparator;

        BestItemFinder(Predicate<RavengardSlot> filter, Comparator<RavengardSlot> comparator) {
            this.filter = filter;
            this.comparator = comparator;
        }

        RavengardSlot find(List<RavengardSlot> slots) {
            return find(slots, RavengardSlot.EMPTY);
        }

        RavengardSlot find(List<RavengardSlot> slots, RavengardSlot defaultSlot) {
            slots = slots.stream().filter(filter).toList();
            RavengardSlot bestSlot = defaultSlot;
            for (RavengardSlot slot : slots) {
                if (!filter.test(bestSlot) || comparator.compare(slot, bestSlot) > 0)
                    bestSlot = slot;
            }
            return bestSlot;
        }
    }

    private static Map<EquipmentSlots, RavengardSlot> findBestEquipmentSlots(List<RavengardSlot> slots, RavengardClass selectedClass) {
        RavengardContainerMenu menu = RavengardContainerMenu.getContainerMenu();
        slots = slots.reversed().stream().filter(slot -> slot.item().isFor(selectedClass)).toList();
        return Map.of(
                EquipmentSlots.MELEE,
                new BestItemFinder(slot -> slot.item() instanceof MeleeWeapon, weaponComparator).find(slots),
                EquipmentSlots.RANGE,
                new BestItemFinder(slot -> slot.item() instanceof RangedWeapon, weaponComparator).find(slots),
                EquipmentSlots.CHESTPLATE,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE), armorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getChestplateItem())),
                EquipmentSlots.LEGGINGS,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS), armorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getLeggingsItem())),
                EquipmentSlots.BOOTS,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS), armorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getBootsItem())),
                EquipmentSlots.SHIELD,
                new BestItemFinder(slot -> slot.item() instanceof Shield, armorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getShieldItem())),
                EquipmentSlots.NECKLACE,
                new BestItemFinder(slot -> slot.item() instanceof Accessory && slot.item().isOf(ItemType.NECKLACE), staminaRegenAttributeComparator).find(slots),
                EquipmentSlots.EARRING,
                new BestItemFinder(slot -> slot.item() instanceof Accessory && slot.item().isOf(ItemType.NECKLACE), cooldownReductionAttributeComparator).find(slots),
                EquipmentSlots.BELT,
                new BestItemFinder(slot -> slot.item() instanceof Accessory && slot.item().isOf(ItemType.NECKLACE), defenseAttributeComparator).find(slots),
                EquipmentSlots.RING,
                new BestItemFinder(slot -> slot.item() instanceof Accessory && slot.item().isOf(ItemType.NECKLACE), attackDamageAttributeComparator).find(slots)
        );
    }

    private static Map<EquipmentSlots, RavengardSlot> findBestStarrableUpgrades(List<RavengardSlot> slots, RavengardClass selectedClass) {
        RavengardContainerMenu menu = RavengardContainerMenu.getContainerMenu();
        slots = slots.reversed().stream().filter(slot -> slot.item().isFor(selectedClass)).toList();
        return Map.of(
                EquipmentSlots.MELEE,
                new BestItemFinder(slot -> slot.item() instanceof MeleeWeapon, starrableWeaponComparator).find(slots),
                EquipmentSlots.RANGE,
                new BestItemFinder(slot -> slot.item() instanceof RangedWeapon, starrableWeaponComparator).find(slots),
                EquipmentSlots.CHESTPLATE,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE), starrableArmorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getChestplateItem())),
                EquipmentSlots.LEGGINGS,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS), starrableArmorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getLeggingsItem())),
                EquipmentSlots.BOOTS,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS), starrableArmorComparator)
                        .find(slots, menu.isPlayerInventory() ? RavengardSlot.EMPTY : new RavengardSlot(null, NOT_FOUND_INDEX, menu.getBootsItem()))
                );
    }

    private static Map<EquipmentSlots, RavengardSlot> findPossibleEquipmentUpgradesFor(List<RavengardSlot> slots, RavengardPlayer player) {
        Map<EquipmentSlots, RavengardSlot> possibleUpgrades = new HashMap<>();
        slots = slots.stream().filter(slot -> slot.item().isFor(player.getSelectedClass()) && !(getBestEquipmentSlots().containsValue(slot) && getBestStarrableUpgradeSlots().containsValue(slot))).toList();
        if (player.getMainhandItem() instanceof Weapon)
            possibleUpgrades.put(
                    player.getMainhandItem() instanceof MeleeWeapon ? EquipmentSlots.MELEE : EquipmentSlots.RANGE,
                    new BestItemFinder(slot -> ((player.getMainhandItem() instanceof MeleeWeapon && slot.item() instanceof MeleeWeapon) || (player.getMainhandItem() instanceof RangedWeapon && slot.item() instanceof RangedWeapon)), weaponComparator).find(slots)
            );
        possibleUpgrades.put(
                EquipmentSlots.CHESTPLATE,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE), armorComparator)
                        .find(slots, new RavengardSlot(null, NOT_FOUND_INDEX, player.getChestplateItem()))
        );
        possibleUpgrades.put(
                EquipmentSlots.LEGGINGS,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS), armorComparator)
                        .find(slots, new RavengardSlot(null, NOT_FOUND_INDEX, player.getLeggingsItem()))
        );
        possibleUpgrades.put(
                EquipmentSlots.BOOTS,
                new BestItemFinder(slot -> slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS), armorComparator)
                        .find(slots, new RavengardSlot(null, NOT_FOUND_INDEX, player.getBootsItem()))
        );
        if (player.getSelectedClass() == RavengardClass.KNIGHT)
            possibleUpgrades.put(
                    EquipmentSlots.SHIELD,
                    new BestItemFinder(slot -> slot.item() instanceof Shield, armorComparator)
                            .find(slots, new RavengardSlot(null, NOT_FOUND_INDEX, player.getShieldItem()))
            );

        return possibleUpgrades;
    }

    public synchronized static Map<EquipmentSlots, RavengardSlot> getBestEquipmentSlots() {
        return bestEquipmentSlots;
    }

    public synchronized static Map<EquipmentSlots, RavengardSlot> getBestStarrableUpgradeSlots() {
        return bestStarrableEquipmentUpgradeSlots;
    }

    public synchronized static Map<RavengardPlayer, Map<EquipmentSlots, RavengardSlot>> getTeammateEquipmentUpgradeSlots() {
        return teammateEquipmentUpgradeSlots;
    }
}
