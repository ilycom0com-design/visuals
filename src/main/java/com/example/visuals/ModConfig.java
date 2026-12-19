package com.example.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
    public static ModConfig I = new ModConfig();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public float handX = 0f, handY = 0f, handZ = 0f, handScale = 1f;
    public boolean customSky = false;
    public float skyR = 0.48f, skyG = 0.18f, skyB = 0.97f;
    public boolean esp = false;
    public float espR = 1f, espG = 0f, espB = 0.33f;

    public int espColor() {
        return ((int) (espR * 255) << 16) | ((int) (espG * 255) << 8) | (int) (espB * 255);
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("visuals.json");
    }

    public static void load() {
        try (Reader r = Files.newBufferedReader(file())) {
            ModConfig c = GSON.fromJson(r, ModConfig.class);
            if (c != null) I = c;
        } catch (Exception ignored) {
        }
    }

    public void save() {
        try (Writer w = Files.newBufferedWriter(file())) {
            GSON.toJson(this, w);
        } catch (Exception ignored) {
        }
    }
}
