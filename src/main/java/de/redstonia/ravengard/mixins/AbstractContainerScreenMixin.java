package de.redstonia.ravengard.mixins;

import static de.redstonia.ravengard.Redgard.CLIENT;

import java.awt.Color;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import de.redstonia.ravengard.highlighting.SlotHighlighterManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import de.redstonia.ravengard.Redgard;
import de.redstonia.ravengard.item.RavengardItem;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin<T extends AbstractContainerMenu> {
    @Shadow
    protected T menu;


    //Dev method
    @SuppressWarnings("unused")
    private void redgard$renderSlotNumbers(final GuiGraphicsExtractor graphics) {
        this.menu.slots.forEach((slot) -> {
            graphics.centeredText(CLIENT.font, "" + slot.getContainerSlot(), slot.x + 8, slot.y + 8, Color.BLACK.getRGB());
        });
    }

    @Inject(method = "extractSlots", at = @At("RETURN"))
    protected void redgard$extractSlots(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, CallbackInfo info) {
        try {
            if (!Redgard.isInsideDungeon())
                return;
            SlotHighlighterManager.render(graphics, this.menu);
        } catch (Exception e) {
            e.printStackTrace();
        }
        //redgard$renderSlotNumbers(graphics);
    }
}
