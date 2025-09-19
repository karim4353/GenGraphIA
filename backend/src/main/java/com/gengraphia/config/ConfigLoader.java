package com.gengraphia.config;

import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Tiny config helper that reads scenario JSON files (keeps minimal external deps).
 */
public class ConfigLoader {
    public static String loadRaw(String path) throws Exception {
        return new String(Files.readAllBytes(Paths.get(path)));
    }
}
