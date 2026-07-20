package com.BlackSouls.BlackSoulsMod;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class BSConfig {
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("blacksouls.properties");
    public static final ConfigSpec COMMON_SPEC = new ConfigSpec();
    public static final ConfigSpec CLIENT_SPEC = COMMON_SPEC;
    public static final BooleanValue ENABLE_CUSTOM_MAIN_MENU = new BooleanValue("enableCustomMainMenu", true);
    public static final BooleanValue ALLOW_PLAYER_EXTRA_MODES = new BooleanValue("allowPlayerExtraModes", false);
    public static final BooleanValue ENABLE_LOW_SEN_JUMPSCARE = new BooleanValue("enableLowSenJumpscare", true);
    public static final BooleanValue SHOW_COMBAT_DAMAGE_CHAT = new BooleanValue("showCombatDamageChat", true);

    private BSConfig() {
    }

    public static void load() {
        Properties properties = new Properties();
        if (Files.isRegularFile(PATH)) {
            try (Reader reader = Files.newBufferedReader(PATH, StandardCharsets.UTF_8)) {
                properties.load(reader);
            } catch (IOException exception) {
                BlackSouls.LOGGER.error("Failed to load config", exception);
            }
        }
        ENABLE_CUSTOM_MAIN_MENU.load(properties);
        ALLOW_PLAYER_EXTRA_MODES.load(properties);
        ENABLE_LOW_SEN_JUMPSCARE.load(properties);
        SHOW_COMBAT_DAMAGE_CHAT.load(properties);
        COMMON_SPEC.save();
    }

    public static final class BooleanValue {
        private final String key;
        private final boolean defaultValue;
        private boolean value;

        private BooleanValue(String key, boolean defaultValue) {
            this.key = key;
            this.defaultValue = defaultValue;
            this.value = defaultValue;
        }

        public boolean get() {
            return this.value;
        }

        public void set(boolean value) {
            this.value = value;
        }

        private void load(Properties properties) {
            this.value = Boolean.parseBoolean(properties.getProperty(this.key, Boolean.toString(this.defaultValue)));
        }
    }

    public static final class ConfigSpec {
        public void save() {
            Properties properties = new Properties();
            properties.setProperty(ENABLE_CUSTOM_MAIN_MENU.key, Boolean.toString(ENABLE_CUSTOM_MAIN_MENU.value));
            properties.setProperty(ALLOW_PLAYER_EXTRA_MODES.key, Boolean.toString(ALLOW_PLAYER_EXTRA_MODES.value));
            properties.setProperty(ENABLE_LOW_SEN_JUMPSCARE.key, Boolean.toString(ENABLE_LOW_SEN_JUMPSCARE.value));
            properties.setProperty(SHOW_COMBAT_DAMAGE_CHAT.key, Boolean.toString(SHOW_COMBAT_DAMAGE_CHAT.value));
            try {
                Files.createDirectories(PATH.getParent());
                try (Writer writer = Files.newBufferedWriter(PATH, StandardCharsets.UTF_8)) {
                    properties.store(writer, null);
                }
            } catch (IOException exception) {
                BlackSouls.LOGGER.error("Failed to save config", exception);
            }
        }
    }
}
