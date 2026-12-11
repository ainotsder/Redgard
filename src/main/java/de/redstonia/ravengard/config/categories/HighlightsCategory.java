package de.redstonia.ravengard.config.categories;

import de.redstonia.ravengard.config.RedgardConfig;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import net.minecraft.network.chat.Component;

import java.awt.*;

public class HighlightsCategory {
    public static ConfigCategory create(RedgardConfig defaults, RedgardConfig config) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("redgard.config.highlights"))
                .group(colorHighlightGroup(defaults, config))
                .build();
    }

    private static OptionGroup colorHighlightGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.highlights.colorhighlight"))
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.colorhighlight.bestheal"))
                        .binding(defaults.bestHealColor, () -> config.bestHealColor, newValue -> config.bestHealColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.colorhighlight.heal"))
                        .binding(defaults.healColor, () -> config.healColor, newValue -> config.healColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.colorhighlight.beststats"))
                        .binding(defaults.bestStatHighlightColor, () -> config.bestStatHighlightColor, newValue -> config.bestStatHighlightColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.colorhighlight.swapcrowns"))
                        .binding(defaults.swapCrownsColor, () -> config.swapCrownsColor, newValue -> config.swapCrownsColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.highlights.colorhighlight.zerocrowns"))
                        .binding(defaults.zeroCrownsColor, () -> config.zeroCrownsColor, newValue -> config.zeroCrownsColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .build();
    }
}
