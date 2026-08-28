package de.redstonia.ravengard.config.categories;

import de.redstonia.ravengard.config.RedgardConfig;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import net.minecraft.network.chat.Component;

public class GeneralCategory {

    public static ConfigCategory create(RedgardConfig defaults, RedgardConfig config) {
        return ConfigCategory.createBuilder()
                .name(Component.translatable("redgard.config.general"))
                .group(OptionGroup.createBuilder()
                        .name(Component.translatable("redgard.config.general.test"))
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("redgard.config.general.test.setting"))
                                .description(OptionDescription.of(
                                        Component.translatable("redgard.config.general.test.setting.description")))
                                .binding(defaults.test,
                                        () -> config.test,
                                        newValue -> config.test = newValue)
                                .controller(opt -> BooleanControllerBuilder.create(opt)
                                        .coloured(true))
                                .build())
                        .build())
                .build();
    }
}
