package de.redstonia.ravengard.mixins;

import de.redstonia.ravengard.Redgard;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractRecipeBookScreen.class)
public abstract class AbstractRecipeBookScreenMixin {

    @Final
    @Shadow
    private RecipeBookComponent<?> recipeBookComponent;

    @Shadow
    protected abstract ScreenPosition getRecipeBookButtonPosition();

    @Inject(
            method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V",
            at = @At("HEAD")
    )
    private void redgard$highlightHiddenRecipeBookCloseButton(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        if (Redgard.isInsideRavengard() && recipeBookComponent.isVisible()) {
            int x = getRecipeBookButtonPosition().x();
            int y = getRecipeBookButtonPosition().y();
            graphics.fill(x + 2, y + 2, x + 16, y + 14, 0xFF00FF00);
        }
    }
}
