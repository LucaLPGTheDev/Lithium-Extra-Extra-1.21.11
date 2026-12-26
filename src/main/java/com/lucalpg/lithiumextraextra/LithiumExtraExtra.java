package com.lucalpg.lithiumextraextra;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entry point for Lithium Extra Extra.
 *
 * This initial commit intentionally contains only the project foundation.
 */
public final class LithiumExtraExtra implements ModInitializer {
    public static final String MOD_ID = "lithium_extra_extra";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Lithium Extra Extra initialized.");
    }
}
