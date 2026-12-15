package io.github.ceruleaxryo.illusionerspawns;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IllusionerSpawns implements ModInitializer {
    public static final String MOD_ID = "illusioner-spawns";

    // Use the mod id as the logger name so log lines are attributable.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // Load the config now so a broken file is reported at startup.
        IllusionerSpawnsConfig.get();
        LOGGER.info("{} loaded", MOD_ID);
    }
}
