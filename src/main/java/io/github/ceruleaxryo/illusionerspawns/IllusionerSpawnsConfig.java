package io.github.ceruleaxryo.illusionerspawns;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Settings from config/illusioner_spawns.json, loaded once on first access. */
public final class IllusionerSpawnsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final IllusionerSpawnsConfig INSTANCE = load();

    public boolean enabled = true;
    public MansionSettings mansion = new MansionSettings();
    public RaidSettings raid = new RaidSettings();

    public static class MansionSettings {
        public boolean enabled = true;
        /** Chance that a Warrior marker spawns an Illusioner instead of a Vindicator. */
        public float chance = 0.2F;
    }

    public static class RaidSettings {
        public boolean enabled = true;
        /** First wave that gets Illusioners; later waves, including the bonus wave, get them too. */
        public int minWave = 5;
        /** Illusioners added to each qualifying wave. */
        public int count = 1;
    }

    public static IllusionerSpawnsConfig get() {
        return INSTANCE;
    }

    private static IllusionerSpawnsConfig load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(IllusionerSpawns.MOD_ID + ".json");
        IllusionerSpawnsConfig config = new IllusionerSpawnsConfig();
        if (Files.exists(path)) {
            try {
                IllusionerSpawnsConfig read = GSON.fromJson(Files.readString(path), IllusionerSpawnsConfig.class);
                if (read != null) {
                    config = read;
                }
            } catch (IOException | JsonParseException e) {
                IllusionerSpawns.LOGGER.error("Could not read {}, using defaults", path, e);
            }
        } else {
            try {
                Files.writeString(path, GSON.toJson(config));
            } catch (IOException e) {
                IllusionerSpawns.LOGGER.error("Could not write default config to {}", path, e);
            }
        }
        config.sanitize();
        return config;
    }

    // Keep null or out-of-range values from reaching the mixins.
    private void sanitize() {
        if (mansion == null) {
            mansion = new MansionSettings();
        }
        if (raid == null) {
            raid = new RaidSettings();
        }
        mansion.chance = Math.max(0F, Math.min(1F, mansion.chance));
        raid.minWave = Math.max(1, raid.minWave);
        raid.count = Math.max(0, raid.count);
    }
}
