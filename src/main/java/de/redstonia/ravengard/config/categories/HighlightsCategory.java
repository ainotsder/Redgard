package de.redstonia.ravengard.config.categories;

import de.redstonia.ravengard.config.RedgardConfig;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import net.minecraft.network.chat.Component;

import java.awt.*;

public class HighlightsCategory {
    public static ConfigCategory create(RedgardConfig defaults, RedgardConfig config) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("redgard.config.highlights"))
                .group(itemUpgradeGroup(defaults, config))
                .group(crownValueGroup(defaults, config))
                .group(consumablesGroup(defaults, config))
                .build();
    }

    private static OptionGroup itemUpgradeGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.highlights.item_upgrades"))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.enabled"))
                        .binding(defaults.enableBestStatHighlighter, () -> config.enableBestStatHighlighter, newValue -> config.enableBestStatHighlighter = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.item_upgrades.best_stats"))
                        .binding(defaults.bestStatHighlightColor, () -> config.bestStatHighlightColor, newValue -> config.bestStatHighlightColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .build();
    }

    private static OptionGroup crownValueGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.highlights.crown_value"))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.enabled"))
                        .binding(defaults.enableCrownValueHighlighter, () -> config.enableCrownValueHighlighter, newValue -> config.enableCrownValueHighlighter = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.crown_value.swap_items"))
                        .binding(defaults.swapCrownsColor, () -> config.swapCrownsColor, newValue -> config.swapCrownsColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                .name(Component.translatable("redgard.config.highlights.crown_value.zero_crowns"))
                        .binding(defaults.zeroCrownsColor, () -> config.zeroCrownsColor, newValue -> config.zeroCrownsColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .build();
    }

    private static OptionGroup consumablesGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.highlights.consumables"))
                .option(Option.<Boolean>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.enabled"))
                        .binding(defaults.enableConsumablesHighlighter, () -> config.enableConsumablesHighlighter, newValue -> config.enableConsumablesHighlighter = newValue)
                        .controller(opt -> BooleanControllerBuilder.create(opt).onOffFormatter().coloured(true))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.consumables.best_healing"))
                        .binding(defaults.bestHealColor, () -> config.bestHealColor, newValue -> config.bestHealColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.consumables.other_healing"))
                        .binding(defaults.healColor, () -> config.healColor, newValue -> config.healColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .build();
    }
}
