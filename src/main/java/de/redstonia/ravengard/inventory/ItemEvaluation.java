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
import java.util.stream.Stream;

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

    private static int compareAttributes(RavengardSlot item1, RavengardSlot item2, RavengardAttribute attribute) {
        Comparator<RavengardSlot> attributeComparator = Comparator.comparing(
                slot -> slot.item().getAttributes().get(attribute).value());
        return attributeComparator.compare(item1, item2);
    }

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

    private static Map<EquipmentSlots, RavengardSlot> findBestEquipmentSlots(List<RavengardSlot> slots, RavengardClass selectedClass) {
        return Map.of(
                EquipmentSlots.MELEE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof MeleeWeapon)
                        .max(weaponComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.RANGE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof RangedWeapon)
                        .max(weaponComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.CHESTPLATE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE))
                        .max(armorComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.LEGGINGS,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS))
                        .max(armorComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.BOOTS,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS))
                        .max(armorComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.SHIELD,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Shield)
                        .max(armorComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.NECKLACE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.NECKLACE))
                        .max((slot1, slot2) -> compareAttributes(slot1, slot2, RavengardAttribute.STAMINA_REGEN))
                        .orElse(RavengardSlot.EMPTY),
                EquipmentSlots.EARRING,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.EARRING))
                        .max((slot1, slot2) -> compareAttributes(slot1, slot2, RavengardAttribute.ABILITY_COOLDOWN_REDUCTION))
                        .orElse(RavengardSlot.EMPTY),
                EquipmentSlots.BELT,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.BELT))
                        .max((slot1, slot2) -> compareAttributes(slot1, slot2, RavengardAttribute.DEFENSE))
                        .orElse(RavengardSlot.EMPTY),
                EquipmentSlots.RING,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.RING))
                        .max((slot1, slot2) -> compareAttributes(slot1, slot2, RavengardAttribute.ATTACK_DAMAGE))
                        .orElse(RavengardSlot.EMPTY)
        );
    }

    private static Map<EquipmentSlots, RavengardSlot> findBestStarrableUpgrades(List<RavengardSlot> slots, RavengardClass selectedClass) {
        return Map.of(
                EquipmentSlots.MELEE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof MeleeWeapon)
                        .max(starrableWeaponComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.RANGE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof RangedWeapon)
                        .max(starrableWeaponComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.CHESTPLATE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE))
                        .max(starrableArmorComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.LEGGINGS,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS))
                        .max(starrableArmorComparator).orElse(RavengardSlot.EMPTY),
                EquipmentSlots.BOOTS,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS))
                        .max(starrableArmorComparator).orElse(RavengardSlot.EMPTY)
        );
    }

    private static Map<EquipmentSlots, RavengardSlot> findPossibleEquipmentUpgradesFor(List<RavengardSlot> slots, RavengardPlayer player) {
        Map<EquipmentSlots, RavengardSlot> possibleUpgrades = new HashMap<>();
        slots = Stream.concat(
                        player.getEquippedItems().stream().map(item -> new RavengardSlot(null, NOT_FOUND_INDEX, item)),
                        slots.stream().filter(slot -> !(getBestEquipmentSlots().containsValue(slot) && getBestStarrableUpgradeSlots().containsValue(slot)))
                ).toList();
        RavengardClass selectedClass = player.getSelectedClass();
        if (player.getMainhandItem() instanceof Weapon)
            possibleUpgrades.put(
                    player.getMainhandItem() instanceof MeleeWeapon ? EquipmentSlots.MELEE : EquipmentSlots.RANGE,
                    slots.stream()
                            .filter(slot -> slot.item().isFor(selectedClass) &&
                                    ((player.getMainhandItem() instanceof MeleeWeapon && slot.item() instanceof MeleeWeapon) || (player.getMainhandItem() instanceof RangedWeapon && slot.item() instanceof RangedWeapon)))
                            .max(weaponComparator).orElse(RavengardSlot.EMPTY)
            );
        possibleUpgrades.put(
                EquipmentSlots.CHESTPLATE,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE))
                        .max(armorComparator).orElse(RavengardSlot.EMPTY)
        );
        possibleUpgrades.put(
                EquipmentSlots.LEGGINGS,
                slots.stream()
                        .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS))
                        .max(armorComparator).orElse(RavengardSlot.EMPTY)
        );
        possibleUpgrades.put(
                EquipmentSlots.BOOTS,
                slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS))
                .max(armorComparator).orElse(RavengardSlot.EMPTY)
        );
        if (selectedClass == RavengardClass.KNIGHT)
            possibleUpgrades.put(
                    EquipmentSlots.SHIELD,
                    slots.stream()
                            .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Shield)
                            .max(armorComparator).orElse(RavengardSlot.EMPTY)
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
