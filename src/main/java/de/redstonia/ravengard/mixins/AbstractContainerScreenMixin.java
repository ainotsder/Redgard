package de.redstonia.ravengard.mixins;

import static de.redstonia.ravengard.Redgard.CLIENT;

import java.awt.Color;

import de.redstonia.ravengard.commands.DevTestCommands;
import de.redstonia.ravengard.highlighting.SlotHighlighterManager;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.network.chat.Component;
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

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen implements MenuAccess<T> {

    private AbstractContainerScreenMixin() {super(Component.literal("Something went very wrong lol"));}

    @Final
    @Shadow
    protected T menu;

    @Unique
    private void redgard$renderSlotNumbers(final GuiGraphicsExtractor graphics) {
        this.menu.slots.forEach((slot) -> {
            graphics.centeredText(CLIENT.font, "" + slot.getContainerSlot(), slot.x + 8, slot.y + 8, Color.CYAN.getRGB());
        });
    }

    @Inject(method = "extractSlots", at = @At("RETURN"))
    protected void redgard$extractSlots(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, CallbackInfo info) {
        try {
            if(DevTestCommands.renderSlotIds)
                redgard$renderSlotNumbers(graphics);
            if (!Redgard.isInsideRavengard())
                return;
            SlotHighlighterManager.render(graphics, this.menu, super.getTitle());
        } catch (Exception e) {
            Redgard.LOGGER.error("Prevented UI crash: ", e);
        }
    }
}
