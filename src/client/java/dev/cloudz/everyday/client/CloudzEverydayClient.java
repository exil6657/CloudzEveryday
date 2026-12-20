package dev.cloudz.everyday.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Client-only registration point. No client classes are referenced by the common entrypoint. */
public final class CloudzEverydayClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("cloudzeveryday/client");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Cloudz Everyday+ client entrypoint ready.");
    }
}
