package com.smartcity.smartcity.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public final class EnvLoader {

    private EnvLoader() {
    }

    public static void load() {
        Path path = Paths.get(".env");
        if (!Files.exists(path)) return;
        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                if (line == null) continue;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int idx = line.indexOf('=');
                if (idx <= 0) continue;
                String key = line.substring(0, idx).trim();
                String val = line.substring(idx + 1).trim();
                if ((val.startsWith("\"") && val.endsWith("\"")) || (val.startsWith("'") && val.endsWith("'"))) {
                    val = val.substring(1, val.length() - 1);
                }
                if (System.getProperty(key) == null && System.getenv(key) == null) {
                    System.setProperty(key, val);
                }
            }
        } catch (IOException ignored) {
        }
    }
}

