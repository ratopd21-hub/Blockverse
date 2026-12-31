package com.secompany.opense;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class OpenSEConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("opense.json");

    public static boolean hudEnabled = true;
    public static boolean fpsEnabled = true;
    public static boolean coordinatesEnabled = true;

    private OpenSEConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try (Reader reader = Files.newBufferedReader(FILE)) {
            Data data = GSON.fromJson(reader, Data.class);
            if (data != null) {
                hudEnabled = data.hudEnabled;
                fpsEnabled = data.fpsEnabled;
                coordinatesEnabled = data.coordinatesEnabled;
            }
        } catch (Exception ignored) {
            // Defaults remain enabled if the configuration cannot be read.
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Data data = new Data();
            data.hudEnabled = hudEnabled;
            data.fpsEnabled = fpsEnabled;
            data.coordinatesEnabled = coordinatesEnabled;
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                GSON.toJson(data, writer);
            }
        } catch (Exception ignored) {
            // The mod remains usable even if configuration saving fails.
        }
    }

    private static final class Data {
        boolean hudEnabled = true;
        boolean fpsEnabled = true;
        boolean coordinatesEnabled = true;
    }
}
