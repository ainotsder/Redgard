package de.redstonia.ravengard.highlighting;

import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static de.redstonia.ravengard.Redgard.CLIENT;

public class RavengardContainerMenu {

    public final AbstractContainerMenu underlyingMenu;
    private final Inventory playerInv;
    private final RavengardItem[] items;
    private final RavengardSlot[] slots;

    private boolean isShopGUI = false;
    private boolean isLockBoxGUI = false;
    private boolean isProfileViewGUI = false;
    private boolean isCraftingGUI = false;
    private boolean isSalvagingGUI = false;

    private int necklaceSlotId = -1;
    private int earringSlotId = -1;
    private int beltSlotId = -1;
    private int ringSlotId = -1;

    private int helmetSlotId = -1;
    private int chestplateSlotId = -1;
    private int leggingsSlotId = -1;
    private int bootsSlotId = -1;
    private int shieldSlotId = -1;

    public RavengardContainerMenu(@NotNull AbstractContainerMenu underlyingMenu, @NotNull Component title) {
        assert CLIENT.player != null;
        this.playerInv = CLIENT.player.getInventory();
        this.underlyingMenu = underlyingMenu;
        this.items = new RavengardItem[this.underlyingMenu.slots.size()];
        this.slots = new RavengardSlot[this.items.length];
        int i = 0;
        for (var slot : this.underlyingMenu.slots) {
            handleSpecializedSlots(slot);
            items[i] = RavengardItem.getOfOrDummy(slot.getItem());
            slots[i] = new RavengardSlot(this, i, items[i]);
            i++;
        }
        this.isLockBoxGUI = title.getString().endsWith("Lock Box");
        this.isProfileViewGUI = title.getString().endsWith("Inspect");
        this.isCraftingGUI = title.getString().endsWith("Crafting");;
        this.isSalvagingGUI = title.getString().endsWith("Salvaging");;
    }

    private void handleSpecializedSlots(Slot slot) {
        if (CLIENT.player == null)
            return;
        if (!CLIENT.player.getInventory().equals(slot.container)) {
            if(slot.getContainerSlot() == 36 && slot.getItem().getHoverName().getString().endsWith("Sell"))
                this.isShopGUI = true;
            return;
        }
        final var slotId = slot.index;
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

    public RavengardItem getItem(int slotId) {
        if (slotId >= this.items.length || slotId < 0)
            return RavengardItem.getOfOrDummy(ItemStack.EMPTY);
        return this.items[slotId];
    }

    public Slot getMcSlot(int globalSlotId) {
        return this.underlyingMenu.getSlot(globalSlotId);
    }

    public List<RavengardItem> items() {
        return List.of(this.items);
    }

    public List<RavengardSlot> slots() {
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
        return this.getHelmetSlotId() != -1 ? this.getItem(this.getHelmetSlotId()) : RavengardItem.getOfOrDummy(playerInv.getItem(39));
    }

    public int getChestplateSlotId() {
        return chestplateSlotId;
    }

    public RavengardItem getChestplateItem() {
        return this.getChestplateSlotId() != -1 ? this.getItem(this.getChestplateSlotId()) : RavengardItem.getOfOrDummy(playerInv.getItem(38));
    }

    public int getLeggingsSlotId() {
        return leggingsSlotId;
    }

    public RavengardItem getLeggingsItem() {
        return this.getLeggingsSlotId() != -1 ? this.getItem(this.getLeggingsSlotId()) : RavengardItem.getOfOrDummy(playerInv.getItem(37));
    }

    public int getBootsSlotId() {
        return bootsSlotId;
    }

    public RavengardItem getBootsItem() {
        return this.getBootsSlotId() != -1 ? this.getItem(this.getBootsSlotId()) : RavengardItem.getOfOrDummy(playerInv.getItem(36));
    }

    public int getShieldSlotId() {
        return shieldSlotId;
    }

    public RavengardItem getShieldItem() {
        return this.getShieldSlotId() != -1 ? this.getItem(this.getShieldSlotId()) : RavengardItem.getOfOrDummy(playerInv.getItem(40));
    }

    public boolean isShopGUI() {
        return this.isShopGUI;
    }

    public boolean isLockBoxGUI() {
        return this.isLockBoxGUI;
    }

    public boolean isProfileViewGUI() {
        return this.isProfileViewGUI;
    }

    public boolean isCraftingGUI() {
        return this.isCraftingGUI;
    }

    public boolean isSalvagingGUI() {
        return this.isSalvagingGUI;
    }

    public boolean isCustomGUI() {
        return isShopGUI() || isLockBoxGUI() || isProfileViewGUI() || isCraftingGUI() || isSalvagingGUI();
    }

    public static boolean isPlayerInventory() {
        return CLIENT.gui.screen() instanceof InventoryScreen;
    }
}
