package de.redstonia.ravengard.config.categories;

import de.redstonia.ravengard.config.RedgardConfig;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import net.minecraft.network.chat.Component;

import java.awt.*;

public class GeneralCategory {

    public static ConfigCategory create(RedgardConfig defaults, RedgardConfig config) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("redgard.config.general"))
                .group(colorHighlightGroup(defaults, config))
                .build();
    }

    //This shit feels really fucking repetitive gotta find a way to fix that
    private static OptionGroup colorHighlightGroup(RedgardConfig defaults, RedgardConfig config) {
        return OptionGroup.createBuilder()
                .name(Component.translatable("redgard.config.general.colorhighlight"))
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.general.colorhighlight.bestheal"))
                        .binding(defaults.bestHealColor, () -> config.bestHealColor, newValue -> config.bestHealColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.general.colorhighlight.heal"))
                        .binding(defaults.healColor, () -> config.healColor, newValue -> config.healColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.general.colorhighlight.beststats"))
                        .binding(defaults.bestStatHighlightColor, () -> config.bestStatHighlightColor, newValue -> config.bestStatHighlightColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.general.colorhighlight.swapcrowns"))
                        .binding(defaults.swapCrownsColor, () -> config.swapCrownsColor, newValue -> config.swapCrownsColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .option(Option.<Color>createBuilder()
                        .name(Component.translatable("redgard.config.general.colorhighlight.zerocrowns"))
                        .binding(defaults.zeroCrownsColor, () -> config.zeroCrownsColor, newValue -> config.zeroCrownsColor = newValue)
                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(false))
                        .build())
                .build();

    }
}
