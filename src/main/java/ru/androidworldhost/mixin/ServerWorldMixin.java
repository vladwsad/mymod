package ru.androidworldhost;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AndroidWorldHost implements ModInitializer {
    public static final String MOD_ID = "androidworldhost";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("AndroidWorldHost loaded. Empty-server world ticking will be paused.");
    }
}
