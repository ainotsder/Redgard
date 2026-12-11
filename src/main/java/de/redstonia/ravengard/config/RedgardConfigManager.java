package de.redstonia.ravengard.config;

import com.google.gson.FieldNamingPolicy;
import de.redstonia.ravengard.config.categories.GeneralCategory;
import de.redstonia.ravengard.config.categories.HighlightsCategory;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.nio.file.Path;

import static de.redstonia.ravengard.Redgard.LOGGER;
import static de.redstonia.ravengard.Redgard.CLIENT;

public class RedgardConfigManager {
    public static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("redgard.json5");
    protected static ConfigClassHandler<RedgardConfig> HANDLER = ConfigClassHandler.createBuilder(RedgardConfig.class)
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(PATH)
                    .setJson5(true)
                    .appendGsonBuilder(builder -> builder
                            .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY))
                    .build())
            .build();

    public static void init() {
        HANDLER.load();
        LOGGER.debug("Initialized Config Manager!");
    }

    public static RedgardConfig getInstance() {
        return HANDLER.instance();
    }

    public static RedgardConfig initInstance() {
        init();
        return getInstance();
    }

    public static void save() {
        HANDLER.save();
    }

    public static Screen createGui(Screen parent) {
        return YetAnotherConfigLib.create(HANDLER, (defaults, config, builder) -> builder
                .title(Component.translatable("redgard.config.title"))
                .category(GeneralCategory.create(defaults, config))
                .category(HighlightsCategory.create(defaults, config))
                .save(RedgardConfigManager::save)
        ).generateScreen(parent);
    }

    public static void open() {
        CLIENT.execute(() -> {
            CLIENT.gui.setScreen(createGui(CLIENT.gui.screen()));
        });
    }
}

