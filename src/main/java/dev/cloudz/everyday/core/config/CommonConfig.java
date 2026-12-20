package dev.cloudz.everyday.core.config;

import dev.cloudz.everyday.CloudzEveryday;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/** Validated, server-authoritative baseline configuration for the common mod features. */
public final class CommonConfig {
    private static final int SCHEMA_VERSION = 1;
    private static final String FILE_NAME = CloudzEveryday.MOD_ID + ".properties";
    private static Settings current = Settings.defaults();

    private CommonConfig() { }

    public static Settings get() {
        return current;
    }

    public static void load() {
        Path configPath = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        Properties properties = new Properties();
        boolean preserveOriginal = false;

        if (Files.isRegularFile(configPath)) {
            try (InputStream input = Files.newInputStream(configPath)) {
                properties.load(input);
            } catch (IOException | IllegalArgumentException exception) {
                CloudzEveryday.LOGGER.error("Could not read {}. Using safe defaults and preserving the original file.", configPath, exception);
                properties.clear();
                preserveOriginal = true;
            }
        }

        String schemaValue = properties.getProperty("schemaVersion");
        if (schemaValue != null) {
            try {
                int foundSchema = Integer.parseInt(schemaValue.trim());
                if (foundSchema != SCHEMA_VERSION) {
                    CloudzEveryday.LOGGER.warn("Unsupported config schema {} in {}; loading supported defaults and preserving the original file.",
                            foundSchema, configPath);
                    properties.clear();
                    preserveOriginal = true;
                }
            } catch (NumberFormatException exception) {
                CloudzEveryday.LOGGER.warn("Invalid config schema '{}' in {}; loading supported defaults and preserving the original file.",
                        schemaValue, configPath);
                properties.clear();
                preserveOriginal = true;
            }
        }

        current = new Settings(
                bool(properties, "features.photography", true),
                bool(properties, "features.videoRecording", true),
                bool(properties, "features.broadcasting", true),
                bool(properties, "features.externalMedia", true),
                integer(properties, "equipment.hipPouchSlots", 9, 1, 27),
                integer(properties, "equipment.shoulderBagSlots", 18, 1, 54),
                integer(properties, "equipment.largeBackpackSlots", 36, 1, 108),
                bool(properties, "equipment.allowNestedBags", false),
                integer(properties, "broadcast.maximumViewers", 10, 1, 64),
                integer(properties, "broadcast.maximumFps", 30, 1, 60),
                integer(properties, "broadcast.maximumBitrateKbps", 2500, 64, 10000)
        );

        writeNormalized(configPath, current, preserveOriginal);
    }

    private static boolean bool(Properties properties, String key, boolean fallback) {
        String value = properties.getProperty(key);
        if (value == null) return fallback;
        if ("true".equalsIgnoreCase(value.trim())) return true;
        if ("false".equalsIgnoreCase(value.trim())) return false;
        CloudzEveryday.LOGGER.warn("Invalid boolean '{}' for {}; using {}.", value, key, fallback);
        return fallback;
    }

    private static int integer(Properties properties, String key, int fallback, int min, int max) {
        String value = properties.getProperty(key);
        if (value == null) return fallback;
        try {
            int parsed = Integer.parseInt(value.trim());
            int bounded = Math.max(min, Math.min(max, parsed));
            if (bounded != parsed) CloudzEveryday.LOGGER.warn("Clamped {}={} to {} (allowed {}..{}).", key, parsed, bounded, min, max);
            return bounded;
        } catch (NumberFormatException exception) {
            CloudzEveryday.LOGGER.warn("Invalid integer '{}' for {}; using {}.", value, key, fallback);
            return fallback;
        }
    }

    private static void writeNormalized(Path path, Settings settings, boolean preserveOriginal) {
        if (preserveOriginal && Files.isRegularFile(path)) {
            Path backup = path.resolveSibling(path.getFileName() + ".unsupported.bak");
            try {
                Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException exception) {
                CloudzEveryday.LOGGER.error("Could not preserve unsupported config {} as {}; leaving it untouched.", path, backup, exception);
                return;
            }
        }

        Properties normalized = new Properties();
        normalized.setProperty("schemaVersion", Integer.toString(SCHEMA_VERSION));
        normalized.setProperty("features.photography", Boolean.toString(settings.photographyEnabled()));
        normalized.setProperty("features.videoRecording", Boolean.toString(settings.videoRecordingEnabled()));
        normalized.setProperty("features.broadcasting", Boolean.toString(settings.broadcastingEnabled()));
        normalized.setProperty("features.externalMedia", Boolean.toString(settings.externalMediaEnabled()));
        normalized.setProperty("equipment.hipPouchSlots", Integer.toString(settings.hipPouchSlots()));
        normalized.setProperty("equipment.shoulderBagSlots", Integer.toString(settings.shoulderBagSlots()));
        normalized.setProperty("equipment.largeBackpackSlots", Integer.toString(settings.largeBackpackSlots()));
        normalized.setProperty("equipment.allowNestedBags", Boolean.toString(settings.allowNestedBags()));
        normalized.setProperty("broadcast.maximumViewers", Integer.toString(settings.maximumViewers()));
        normalized.setProperty("broadcast.maximumFps", Integer.toString(settings.maximumFps()));
        normalized.setProperty("broadcast.maximumBitrateKbps", Integer.toString(settings.maximumBitrateKbps()));

        Path temporary = path.resolveSibling(path.getFileName() + ".tmp");
        try {
            Files.createDirectories(path.getParent());
            try (OutputStream output = Files.newOutputStream(temporary)) {
                normalized.store(output, "Cloudz Everyday+ common configuration. Values are validated on load.");
            }
            try {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            CloudzEveryday.LOGGER.error("Could not write configuration file {}; continuing with in-memory settings.", path, exception);
            try {
                Files.deleteIfExists(temporary);
            } catch (IOException cleanupException) {
                CloudzEveryday.LOGGER.warn("Could not clean temporary config file {}.", temporary, cleanupException);
            }
        }
    }

    public record Settings(
            boolean photographyEnabled,
            boolean videoRecordingEnabled,
            boolean broadcastingEnabled,
            boolean externalMediaEnabled,
            int hipPouchSlots,
            int shoulderBagSlots,
            int largeBackpackSlots,
            boolean allowNestedBags,
            int maximumViewers,
            int maximumFps,
            int maximumBitrateKbps
    ) {
        private static Settings defaults() {
            return new Settings(true, true, true, true, 9, 18, 36, false, 10, 30, 2500);
        }
    }
}
