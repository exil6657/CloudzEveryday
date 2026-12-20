package dev.cloudz.everyday;

import dev.cloudz.everyday.core.config.CommonConfig;
import dev.cloudz.everyday.core.registry.ModItems;
import dev.cloudz.everyday.core.registry.ModItemGroups;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Common entrypoint. Keep client-specific classes out of this source set. */
public final class CloudzEveryday implements ModInitializer {
    public static final String MOD_ID = "cloudzeveryday";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        CommonConfig.load();
        ModItems.initialize();
        ModItemGroups.initialize();
        LOGGER.info("Cloudz Everyday+ initialised.");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
