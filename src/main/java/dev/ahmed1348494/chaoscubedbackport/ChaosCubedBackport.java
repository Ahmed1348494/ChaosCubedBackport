package dev.ahmed1348494.chaoscubedbackport;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ChaosCubedBackport implements ModInitializer {
    public static final String MOD_ID = "chaoscubedbackport";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModEntities.initialize();
        ModItems.initialize();
        ChaosFlightCommand.register();
        LOGGER.info("Chaos Cubed Backport initialized.");
    }
}
