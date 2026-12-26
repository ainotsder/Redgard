package de.redstonia.ravengard.config.categories;

import de.redstonia.ravengard.config.RedgardConfig;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.network.chat.Component;

import java.awt.Color;

import static de.redstonia.ravengard.Redgard.CLIENT;

public class GeneralCategory {

    public static ConfigCategory create(RedgardConfig defaults, RedgardConfig config) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("redgard.config.general"))
                .group(inventoryButtonsGroup(defaults, config))
                .group(itemTooltipDisplayGroup(defaults, config))
                .group(itemProtectionGroup(defaults, config))
                .group(controlsGroup(defaults, config))
                .build();
    }

    private static OptionGroup inventoryButtonsGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.general.inventorybuttons"))
                .description(OptionDescription.of(Component.translatable("redgard.config.general.inventorybuttons.description")))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.inventorybuttons.enabled"))
                        .description(OptionDescription.of(Component.translatable("redgard.config.general.inventorybuttons.enabled.description")))
                        .binding(defaults.enableInventoryButtons, () -> config.enableInventoryButtons, newValue -> config.enableInventoryButtons = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.inventorybuttons.layout"))
                        .description(OptionDescription.of(Component.translatable("redgard.config.general.inventorybuttons.layout.description")))
                        .binding(defaults.layoutInventoryButtonsHorizontally, () -> config.layoutInventoryButtonsHorizontally, newValue -> config.layoutInventoryButtonsHorizontally = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt)
                                .formatValue(value -> Component.translatable(value ? "redgard.config.general.inventorybuttons.horizontal" : "redgard.config.general.inventorybuttons.vertical")))
                        .build())
                .build();
    }

    private static OptionGroup itemTooltipDisplayGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.general.item_tooltips"))
                .description(OptionDescription.of(Component.translatable("redgard.config.general.item_tooltips.description")))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.item_tooltips.display_dps_tooltip"))
                        .description(OptionDescription.of(Component.translatable("redgard.config.general.item_tooltips.display_dps_tooltip.description")))
                        .binding(defaults.displayDpsInItemTooltip, () -> config.displayDpsInItemTooltip, newValue -> config.displayDpsInItemTooltip = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.item_tooltips.display_starrable_upgrade_tooltip"))
                        .description(OptionDescription.of(Component.translatable("redgard.config.general.item_tooltips.display_starrable_upgrade_tooltip.description")))
                        .binding(defaults.displayStarrableUpgradesInItemTooltip, () -> config.displayStarrableUpgradesInItemTooltip, newValue -> config.displayStarrableUpgradesInItemTooltip = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.item_tooltips.display_teammate_upgrade_tooltip"))
                        .description(OptionDescription.of(Component.translatable("redgard.config.general.item_tooltips.display_teammate_upgrade_tooltip.description")))
                        .binding(defaults.displayTeammateUpgradesInItemTooltip, () -> config.displayTeammateUpgradesInItemTooltip, newValue -> config.displayTeammateUpgradesInItemTooltip = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .build();
    }

    private static OptionGroup itemProtectionGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.general.item_protection"))
                .description(OptionDescription.of(Component.translatable("redgard.config.general.item_protection.description")))
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.general.item_protection.color"))
                        .description(OptionDescription.of(Component.translatable("redgard.config.general.item_protection.color.description")))
                        .binding(defaults.protectedItemColor, () -> config.protectedItemColor, newValue -> config.protectedItemColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .build();
    }

    private static OptionGroup controlsGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("controls.title"))
                .description(OptionDescription.of(Component.translatable("redgard.controls.title.description")))
                .option(ButtonOption.createBuilder()
                        .name(Component.translatable("controls.keybinds"))
                        .description(OptionDescription.of(Component.translatable("redgard.controls.keybinds.description")))
                        .text(Component.literal(""))
                        .action((screen, _) -> CLIENT.gui.setScreen(new KeyBindsScreen(screen, CLIENT.options)))
                        .build())
                .build();
    }
}
