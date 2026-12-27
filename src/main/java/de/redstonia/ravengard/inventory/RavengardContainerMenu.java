package de.redstonia.ravengard.inventory;

import de.redstonia.ravengard.events.ContainerEvents;
import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static de.redstonia.ravengard.Redgard.CLIENT;
import static net.minecraft.world.entity.player.Inventory.NOT_FOUND_INDEX;

public class RavengardContainerMenu {
    private static RavengardContainerMenu instance;

    public static void init() {
        ContainerEvents.ON_CONTAINER_CHANGE.register((menu, inventory, title) -> instance = menu == null ? null : new RavengardContainerMenu(menu, inventory, title));
        ContainerEvents.ON_CONTAINER_UPDATE.register(() -> RavengardContainerMenu.getContainerMenu().updateMenu());
    }

    public static RavengardContainerMenu getContainerMenu() {
        return instance;
    }

    public static boolean isContainerMenuOpen() {
        return instance != null;
    }

    public final AbstractContainerMenu underlyingMenu;
    private final Component title;
    private final Inventory playerInventory;
    private RavengardSlot[] slots;
    private RavengardItem[] items;

    private int necklaceSlotId = NOT_FOUND_INDEX;
    private int earringSlotId = NOT_FOUND_INDEX;
    private int beltSlotId = NOT_FOUND_INDEX;
    private int ringSlotId = NOT_FOUND_INDEX;

    private int helmetSlotId = NOT_FOUND_INDEX;
    private int chestplateSlotId = NOT_FOUND_INDEX;
    private int leggingsSlotId = NOT_FOUND_INDEX;
    private int bootsSlotId = NOT_FOUND_INDEX;
    private int shieldSlotId = NOT_FOUND_INDEX;

    private RavengardContainerMenu(@NotNull AbstractContainerMenu underlyingMenu, @NotNull Inventory inventory, @NotNull Component title) {
        this.playerInventory = inventory;
        this.underlyingMenu = underlyingMenu;
        this.title = title;
        this.underlyingMenu.slots.forEach(this::handleSpecializedSlots);
        updateMenu();
    }

    private synchronized void updateMenu() {
        this.slots = new RavengardSlot[this.underlyingMenu.slots.size() + (!isPlayerInventory() ? 5 : 0)];
        this.items = new RavengardItem[this.slots.length];
        for (int i = 0; i < this.underlyingMenu.slots.size(); i++) {
            Slot slot = this.underlyingMenu.slots.get(i);
            items[i] = RavengardItem.getOfOrDummy(slot.getItem());
            slots[i] = new RavengardSlot(this, i, items[i]);
        }
        // TODO There has to be a better solution for including equipment in non player inventory screens than this
        if (!isPlayerInventory()) {
            var equipmentSlots = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD, EquipmentSlot.OFFHAND};
            for (int i = 0; i < 5; i++) {
                items[i + this.underlyingMenu.slots.size()] = RavengardItem.getOfOrDummy(playerInventory.player.getItemBySlot(equipmentSlots[i]));
                slots[i + this.underlyingMenu.slots.size()] = new RavengardSlot(this, NOT_FOUND_INDEX, items[i + this.underlyingMenu.slots.size()]);
            }
        }
    }

    private void handleSpecializedSlots(Slot slot) {
        final int slotId = slot.index;
        switch (slot.getContainerSlot()) {
            case 9:
                necklaceSlotId = slotId;
                break;
            case 10:
                earringSlotId = slotId;
                break;
            case 11:
                beltSlotId = slotId;
                break;
            case 12:
                ringSlotId = slotId;
                break;

            case 39:
                helmetSlotId = slotId;
                break;
            case 38:
                chestplateSlotId = slotId;
                break;
            case 37:
                leggingsSlotId = slotId;
                break;
            case 36:
                bootsSlotId = slotId;
                break;
            case 40:
                shieldSlotId = slotId;
                break;
        }
    }

    public synchronized RavengardItem getItem(int slotId) {
        if (slotId >= this.items.length || slotId < 0)
            return RavengardItem.getOfOrDummy(ItemStack.EMPTY);
        return this.items[slotId];
    }

    public Slot getMcSlot(int globalSlotId) {
        return globalSlotId != NOT_FOUND_INDEX ? this.underlyingMenu.getSlot(globalSlotId) : null;
    }

    public synchronized List<RavengardItem> items() {
        return List.of(this.items);
    }

    public synchronized List<RavengardSlot> slots() {
        return List.of(this.slots);
    }

    public int size() {
        return items.length;
    }

    public int getNecklaceSlotId() {
        return necklaceSlotId;
    }

    public RavengardItem getNecklaceItem() {
        return this.getItem(this.getNecklaceSlotId());
    }

    public int getEarringSlotId() {
        return earringSlotId;
    }

    public RavengardItem getEarringItem() {
        return this.getItem(this.getEarringSlotId());
    }

    public int getBeltSlotId() {
        return beltSlotId;
    }

    public RavengardItem getBeltItem() {
        return this.getItem(this.getBeltSlotId());
    }

    public int getRingSlotId() {
        return ringSlotId;
    }

    public RavengardItem getRingItem() {
        return this.getItem(this.getRingSlotId());
    }

    public int getHelmetSlotId() {
        return helmetSlotId;
    }

    public RavengardItem getHelmetItem() {
        return this.getHelmetSlotId() != NOT_FOUND_INDEX ? this.getItem(this.getHelmetSlotId()) : RavengardItem.getOfOrDummy(playerInventory.getItem(39));
    }

    public int getChestplateSlotId() {
        return chestplateSlotId;
    }

    public RavengardItem getChestplateItem() {
        return this.getChestplateSlotId() != NOT_FOUND_INDEX ? this.getItem(this.getChestplateSlotId()) : RavengardItem.getOfOrDummy(playerInventory.getItem(38));
    }

    public int getLeggingsSlotId() {
        return leggingsSlotId;
    }

    public RavengardItem getLeggingsItem() {
        return this.getLeggingsSlotId() != NOT_FOUND_INDEX ? this.getItem(this.getLeggingsSlotId()) : RavengardItem.getOfOrDummy(playerInventory.getItem(37));
    }

    public int getBootsSlotId() {
        return bootsSlotId;
    }

    public RavengardItem getBootsItem() {
        return this.getBootsSlotId() != NOT_FOUND_INDEX ? this.getItem(this.getBootsSlotId()) : RavengardItem.getOfOrDummy(playerInventory.getItem(36));
    }

    public int getShieldSlotId() {
        return shieldSlotId;
    }

    public RavengardItem getShieldItem() {
        return this.getShieldSlotId() != NOT_FOUND_INDEX ? this.getItem(this.getShieldSlotId()) : RavengardItem.getOfOrDummy(playerInventory.getItem(40));
    }
    public boolean isShopGUI() {
        return !isPlayerInventory() && this.underlyingMenu.getSlot(36).getItem().getHoverName().getString().endsWith("Sell");
    }

    public boolean isStorageGUI() {
        return this.title.getString().endsWith("Lock Box");
    }

    public boolean isMaterialsGUI() {
        return this.title.getString().endsWith("Materials");
    }

    public boolean isProfileViewGUI() {
        return this.title.getString().endsWith("Inspect");
    }

    public boolean isCraftingGUI() {
        return this.title.getString().endsWith("Crafting");
    }

    public boolean isSalvagingGUI() {
        return this.title.getString().endsWith("Salvaging");
    }

    public boolean isCosmeticsGUI() {
        return this.title.getString().endsWith("Cosmetics");
    }

    public boolean isQuestsGUI() {
        return this.title.getString().endsWith("Quests");
    }

    public boolean isCustomGUI() {
        return isShopGUI() || isStorageGUI() || isMaterialsGUI() || isProfileViewGUI() || isCraftingGUI() || isSalvagingGUI() || isCosmeticsGUI() || isQuestsGUI();
    }

    public boolean isPlayerInventory() {
        return CLIENT.gui.screen() instanceof InventoryScreen;
    }

    public boolean isInventoryFull() {
        return this.playerInventory.getFreeSlot() == NOT_FOUND_INDEX;
    }

    @Override
    public String toString() {
        return  "RavengardContainerMenu(" +
                "title: " + title.getString() + ", " +
                "isShopGUI: " + isShopGUI() + ", " +
                "isStorageGUI: " + isStorageGUI() + ", " +
                "isMaterialsGUI: " + isMaterialsGUI() + ", " +
                "isProfileViewGUI: " + isProfileViewGUI() + ", " +
                "isCraftingGUI: " + isCraftingGUI() + ", " +
                "isSalvagingGUI: " + isSalvagingGUI() + ", " +
                "isCosmeticsGUI: " + isCosmeticsGUI() + ", " +
                "isQuestsGUI: " + isQuestsGUI() + ", " +
                "isPlayerInventory: " + isPlayerInventory() + ", " +
                "isInventoryFull: " + isInventoryFull() + ", " +
                "slotIds: " + getNecklaceSlotId() + " " + getEarringSlotId() + " " + getBeltSlotId() + " " + getRingSlotId() + " " +
                    getHelmetSlotId() + " " + getChestplateSlotId() + " " + getLeggingsSlotId() + " " + getBootsSlotId() + " " + getShieldSlotId() + ", " +
                "items/slots size: " + size() +
                ")";
    }
}
