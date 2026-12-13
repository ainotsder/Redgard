package de.redstonia.ravengard.config.categories;

import de.redstonia.ravengard.config.RedgardConfig;
import dev.isxander.yacl3.api.ButtonOption;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.network.chat.Component;

import static de.redstonia.ravengard.Redgard.CLIENT;

public class GeneralCategory {

    public static ConfigCategory create(RedgardConfig defaults, RedgardConfig config) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("redgard.config.general"))
                .group(inventoryButtonsGroup(defaults, config))
                .group(dpsDisplayGroup(defaults, config))
                .group(controlsGroup(defaults, config))
                .build();
    }

    private static OptionGroup inventoryButtonsGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.general.inventorybuttons"))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.inventorybuttons.enabled"))
                        .binding(defaults.enableInventoryButtons, () -> config.enableInventoryButtons, newValue -> config.enableInventoryButtons = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.inventorybuttons.layout"))
                        .binding(defaults.layoutInventoryButtonsHorizontally, () -> config.layoutInventoryButtonsHorizontally, newValue -> config.layoutInventoryButtonsHorizontally = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt)
                                .formatValue(value -> Component.translatable(value ? "redgard.config.general.inventorybuttons.horizontal" : "redgard.config.general.inventorybuttons.vertical")))
                        .build())
                .build();

    }

    private static OptionGroup dpsDisplayGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.general.item_tooltips"))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.general.item_tooltips.display_dps_tooltip"))
                        .binding(defaults.displayDpsInItemTooltip, () -> config.displayDpsInItemTooltip, newValue -> config.displayDpsInItemTooltip = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .build();
    }

    private static OptionGroup controlsGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("controls.title"))
                .option(ButtonOption.createBuilder()
                        .name(Component.translatable("controls.keybinds"))
                        .text(Component.literal(""))
                        .action((screen, _) -> CLIENT.gui.setScreen(new KeyBindsScreen(screen, CLIENT.options)))
                        .build())
                .build();
    }
}
