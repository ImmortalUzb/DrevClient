package dev.svisuals.config;

import dev.svisuals.module.ClientModule;
import dev.svisuals.module.ModuleManager;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public final class ConfigManager {
    private Path file() { return Path.of("config", "graveclient", "modules.properties"); }

    public void load(ModuleManager manager) {
        Path path = file();
        if (!Files.exists(path)) return;
        Properties properties = new Properties();
        try (InputStream in = Files.newInputStream(path)) {
            properties.load(in);
            for (ClientModule module : manager.all()) {
                module.setEnabled(Boolean.parseBoolean(properties.getProperty(module.name(), "false")));
            }
        } catch (IOException ignored) { }
    }

    public void save(ModuleManager manager) {
        Path path = file();
        try {
            Files.createDirectories(path.getParent());
            Properties properties = new Properties();
            for (ClientModule module : manager.all()) {
                properties.setProperty(module.name(), Boolean.toString(module.enabled()));
            }
            try (OutputStream out = Files.newOutputStream(path)) {
                properties.store(out, "Grave Client configuration");
            }
        } catch (IOException ignored) { }
    }
}
