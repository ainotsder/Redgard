package de.redstonia.ravengard.mixins;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import de.redstonia.ravengard.CustomKeys;
import de.redstonia.ravengard.commands.DevTestCommands;
import de.redstonia.ravengard.events.ContainerEvents;
import de.redstonia.ravengard.inventory.RavengardContainerMenu;
import de.redstonia.ravengard.highlighting.SlotHighlighterManager;
import de.redstonia.ravengard.inventory.InventoryButtons;
import de.redstonia.ravengard.inventory.ItemProtection;
import de.redstonia.ravengard.item.type.RavengardItem;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.redstonia.ravengard.Redgard;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static de.redstonia.ravengard.Redgard.CLIENT;
import static de.redstonia.ravengard.Redgard.CONFIG;
import static net.minecraft.world.inventory.AbstractContainerMenu.SLOT_CLICKED_OUTSIDE;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen implements MenuAccess<T> {

    private AbstractContainerScreenMixin() {super(Component.literal("Something went very wrong lol"));}

    @Final
    @Shadow
    protected T menu;

    @Shadow
    protected Slot hoveredSlot;

    @Shadow
    protected int leftPos;

    @Shadow
    protected int topPos;

    @Final
    @Shadow
    protected int imageWidth;

    @Final
    @Shadow
    protected int imageHeight;

    @Unique
    private final int BUTTON_SIZE = 20;

    @Inject(
            method = "<init>(Lnet/minecraft/world/inventory/AbstractContainerMenu;Lnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/network/chat/Component;II)V",
            at = @At("RETURN")
    )
    private void redgard$onContainerOpen(AbstractContainerMenu menu, Inventory inventory, Component title, int imageWidth, int imageHeight, CallbackInfo ci) {
        ContainerEvents.ON_CONTAINER_CHANGE.invoker().onContainerChange(menu, inventory, title);
        ContainerEvents.ON_CONTAINER_UPDATE.invoker().onContainerUpdate();
    }

    @Inject(
            method = "containerTick",
            at = @At("HEAD")
    )
    private void redgard$updateMenu(CallbackInfo ci) {
        ContainerEvents.ON_CONTAINER_UPDATE.invoker().onContainerUpdate();
    }

    @Inject(
            method = "onClose",
            at = @At("HEAD")
    )
    private void regard$onContainerClose(CallbackInfo ci) {
        ContainerEvents.ON_CONTAINER_CHANGE.invoker().onContainerChange(null, null, null);
    }

    @Unique
    private void redgard$renderSlotNumbers(final GuiGraphicsExtractor graphics) {
        this.menu.slots.forEach(slot -> graphics.centeredText(CLIENT.font, "" + slot.getContainerSlot(), slot.x + 8, slot.y + 8, Color.CYAN.getRGB()));
    }

    @Unique
    private void redgard$renderContainerInfo(final GuiGraphicsExtractor graphics) {
        List<String> containerInfo = new ArrayList<>(List.of(RavengardContainerMenu.getContainerMenu().toString().split("[()]|, ")));
        if (hoveredSlot != null) {
            containerInfo.add("hoveredSlot: " + hoveredSlot.getContainerSlot());
            containerInfo.add(RavengardItem.getOfOrDummy(hoveredSlot.getItem()).toString());
        }
        for (int y = 0; y < containerInfo.size(); y++)
            graphics.text(CLIENT.font, Component.literal(containerInfo.get(y)), imageWidth + 10, 9 * y, Color.WHITE.getRGB());
    }

    @Inject(method = "extractSlots", at = @At("RETURN"))
    protected void redgard$extractSlots(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, CallbackInfo info) {
        try {
            if (DevTestCommands.renderSlotIds)
                redgard$renderSlotNumbers(graphics);
            if (!Redgard.isInsideRavengard())
                return;
            if (DevTestCommands.renderContainerInfo)
                redgard$renderContainerInfo(graphics);
            if (RavengardContainerMenu.isContainerMenuOpen())
                SlotHighlighterManager.render(graphics, this.menu, super.getTitle());
        } catch (Exception e) {
            Redgard.LOGGER.error("Prevented UI crash: ", e);
        }
    }

    @Inject(
            method = "init",
            at = @At("RETURN")
    )
    private void redgard$addInventoryButtons(CallbackInfo ci) {
        if (!Redgard.isInsideRavengard() || !CONFIG.enableInventoryButtons)
            return;
        InventoryButtons.resetSelectedDisplayClass();
        LinearLayout layout = CONFIG.layoutInventoryButtonsHorizontally ? LinearLayout.horizontal() : LinearLayout.vertical();
        List<Button> buttons = InventoryButtons.createInventoryButtons(BUTTON_SIZE);
        for (Button button : buttons) {
            layout.addChild(button);
        }
        int left = CONFIG.layoutInventoryButtonsHorizontally ?
                leftPos + (int) (imageWidth - BUTTON_SIZE * (1.5f * buttons.size() - 0.5f)) / 2 :
                leftPos - 2 * BUTTON_SIZE;
        int top = CONFIG.layoutInventoryButtonsHorizontally ?
                topPos + imageHeight + BUTTON_SIZE :
                topPos + (int) (imageHeight - BUTTON_SIZE * (1.5f * buttons.size() - 0.5f)) / 2;
        layout.spacing(BUTTON_SIZE / 2);
        layout.setPosition(left, top);
        layout.arrangeElements();
        layout.visitWidgets(this::addRenderableWidget);
    }

    @Inject(
            method = "keyPressed",
            at = @At("HEAD"),
            cancellable = true
    )
    private void redgard$onKeyPress(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (!Redgard.isInsideRavengard())
            return;
        if (CustomKeys.ITEM_PROTECTION_KEY.matches(event) && hoveredSlot != null) {
            ItemProtection.toggleItemProtection(hoveredSlot.getItem());
            cir.setReturnValue(true);
            cir.cancel();
        }
    }

    @Inject(
            method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void redgard$preventDropProtectedItem(Slot slot, int slotId, int buttonNum, ContainerInput containerInput, CallbackInfo ci) {
        if (!Redgard.isInsideRavengard())
            return;
        if (ItemProtection.isItemProtected(menu.getCarried()) && slotId == SLOT_CLICKED_OUTSIDE && containerInput != ContainerInput.QUICK_CRAFT)
            ci.cancel(); // Not sure if the Quick Craft check is necessary, dragging protected items felt buggy without it
        if (slot == null)
            return;
        if (ItemProtection.isItemProtected(slot.getItem()) && (containerInput == ContainerInput.THROW || RavengardContainerMenu.getContainerMenu().isShopGUI()))
            ci.cancel();
    }
}
