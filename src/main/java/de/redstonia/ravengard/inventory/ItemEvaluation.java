package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.events.ContainerEvents;
import de.redstonia.ravengard.item.attribute.RavengardAttribute;
import de.redstonia.ravengard.item.tag.ItemType;
import de.redstonia.ravengard.item.tag.RavengardClass;
import de.redstonia.ravengard.item.type.*;

import java.util.List;

public class ItemEvaluation {
    private static RavengardSlot bestMeleeWeaponSlot;
    private static RavengardSlot bestRangedWeaponSlot;
    private static RavengardSlot bestChestplateSlot;
    private static RavengardSlot bestLeggingsSlot;
    private static RavengardSlot bestBootsSlot;
    private static RavengardSlot bestShieldSlot;
    private static RavengardSlot bestNecklaceSlot;
    private static RavengardSlot bestEarringSlot;
    private static RavengardSlot bestBeltSlot;
    private static RavengardSlot bestRingSlot;
    private static RavengardSlot bestStarrableMeleeWeaponSlot;
    private static RavengardSlot bestStarrableRangedWeaponSlot;
    private static RavengardSlot bestStarrableChestplateSlot;
    private static RavengardSlot bestStarrableLeggingsSlot;
    private static RavengardSlot bestStarrableBootsSlot;

    public static void init() {
        ContainerEvents.ON_CONTAINER_UPDATE.register(ItemEvaluation::updateItemEvaluation);
    }

    private static void updateItemEvaluation() {
        RavengardContainerMenu menu = RavengardContainerMenu.getContainerMenu();
        List<RavengardSlot> slots = menu.slots();
        RavengardClass selectedClass = InventoryButtons.getSelectedDisplayClass();
        findBestEquipmentSlots(slots, selectedClass);
        findBestStarrableUpgrades(slots, selectedClass);
    }

    private static int compareAttributes(RavengardItem item1, RavengardItem item2, RavengardAttribute attribute) {
        return (int) Math.signum(item1.getAttributes().get(attribute).value() - item2.getAttributes().get(attribute).value());
    }

    private static int compareArmor(Armor armorItem1, Armor armorItem2) {
        return (int) Math.signum(armorItem1.getDefense() - armorItem2.getDefense());
    }

    private static int compareDamage(Weapon weaponItem1, Weapon weaponItem2) {
        return (int) Math.signum(weaponItem1.getDps() - weaponItem2.getDps());
    }

    private static int compareStarrableArmor(Armor armorItem1, Armor armorItem2) {
        return (int) Math.signum(armorItem1.getDefense() / ((Starrable) armorItem1).getStatBoost() - armorItem2.getDefense() / ((Starrable) armorItem2).getStatBoost());
    }

    private static int compareStarrableDamage(Weapon weaponItem1, Weapon weaponItem2) {
        return (int) Math.signum(weaponItem1.getDps() / ((Starrable) weaponItem1).getStatBoost() - weaponItem2.getDps() / ((Starrable) weaponItem2).getStatBoost());
    }

    private static void findBestEquipmentSlots(List<RavengardSlot> slots, RavengardClass selectedClass) {
        bestMeleeWeaponSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof MeleeWeapon)
                .max((slot1, slot2) -> compareDamage((Weapon) slot1.item(), (Weapon) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestRangedWeaponSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof RangedWeapon)
                .max((slot1, slot2) -> compareDamage((Weapon) slot1.item(), (Weapon) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestChestplateSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE))
                .max((slot1, slot2) -> compareArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestLeggingsSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS))
                .max((slot1, slot2) -> compareArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestBootsSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS))
                .max((slot1, slot2) -> compareArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestShieldSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Shield)
                .max((slot1, slot2) -> compareArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestNecklaceSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.NECKLACE))
                .max((slot1, slot2) -> compareAttributes(slot1.item(), slot2.item(), RavengardAttribute.STAMINA_REGEN))
                .orElse(RavengardSlot.EMPTY);
        bestEarringSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.EARRING))
                .max((slot1, slot2) -> compareAttributes(slot1.item(), slot2.item(), RavengardAttribute.ABILITY_COOLDOWN_REDUCTION))
                .orElse(RavengardSlot.EMPTY);
        bestBeltSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.BELT))
                .max((slot1, slot2) -> compareAttributes(slot1.item(), slot2.item(), RavengardAttribute.DEFENSE))
                .orElse(RavengardSlot.EMPTY);
        bestRingSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof Accessory && slot.item().isOf(ItemType.RING))
                .max((slot1, slot2) -> compareAttributes(slot1.item(), slot2.item(), RavengardAttribute.ATTACK_DAMAGE))
                .orElse(RavengardSlot.EMPTY);
    }

    private static void findBestStarrableUpgrades(List<RavengardSlot> slots, RavengardClass selectedClass) {
        bestStarrableMeleeWeaponSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof MeleeWeapon)
                .max((slot1, slot2) -> compareStarrableDamage((Weapon) slot1.item(), (Weapon) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestStarrableRangedWeaponSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof RangedWeapon)
                .max((slot1, slot2) -> compareStarrableDamage((Weapon) slot1.item(), (Weapon) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestStarrableChestplateSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.CHESTPLATE))
                .max((slot1, slot2) -> compareStarrableArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestStarrableLeggingsSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.LEGGINGS))
                .max((slot1, slot2) -> compareStarrableArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
        bestStarrableBootsSlot = slots.stream()
                .filter(slot -> slot.item().isFor(selectedClass) && slot.item() instanceof ArmorPiece && slot.item().isOf(ItemType.BOOTS))
                .max((slot1, slot2) -> compareStarrableArmor((Armor) slot1.item(), (Armor) slot2.item()))
                .orElse(RavengardSlot.EMPTY);
    }

    public static List<RavengardSlot> getBestEquipmentSlots() {
        return List.of(
                getBestMeleeWeaponSlot(),
                getBestRangedWeaponSlot(),
                getBestChestplateSlot(),
                getBestLeggingsSlot(),
                getBestBootsSlot(),
                getBestShieldSlot(),
                getBestNecklaceSlot(),
                getBestEarringSlot(),
                getBestBeltSlot(),
                getBestRingSlot()
        );
    }

    public static RavengardSlot getBestMeleeWeaponSlot() {
        return bestMeleeWeaponSlot;
    }

    public static RavengardSlot getBestRangedWeaponSlot() {
        return bestRangedWeaponSlot;
    }

    public static RavengardSlot getBestChestplateSlot() {
        return bestChestplateSlot;
    }

    public static RavengardSlot getBestLeggingsSlot() {
        return bestLeggingsSlot;
    }

    public static RavengardSlot getBestBootsSlot() {
        return bestBootsSlot;
    }

    public static RavengardSlot getBestShieldSlot() {
        return bestShieldSlot;
    }

    public static RavengardSlot getBestNecklaceSlot() {
        return bestNecklaceSlot;
    }

    public static RavengardSlot getBestEarringSlot() {
        return bestEarringSlot;
    }

    public static RavengardSlot getBestBeltSlot() {
        return bestBeltSlot;
    }

    public static RavengardSlot getBestRingSlot() {
        return bestRingSlot;
    }

    public static List<RavengardSlot> getBestStarrableUpgradeSlots() {
        return List.of(
                getBestStarrableMeleeWeaponSlot(),
                getBestStarrableRangedWeaponSlot(),
                getBestStarrableChestplateSlot(),
                getBestStarrableLeggingsSlot(),
                getBestStarrableBootsSlot()
        );
    }

    public static RavengardSlot getBestStarrableMeleeWeaponSlot() {
        return bestStarrableMeleeWeaponSlot;
    }

    public static RavengardSlot getBestStarrableRangedWeaponSlot() {
        return bestStarrableRangedWeaponSlot;
    }

    public static RavengardSlot getBestStarrableChestplateSlot() {
        return bestStarrableChestplateSlot;
    }

    public static RavengardSlot getBestStarrableLeggingsSlot() {
        return bestStarrableLeggingsSlot;
    }

    public static RavengardSlot getBestStarrableBootsSlot() {
        return bestStarrableBootsSlot;
    }
}
