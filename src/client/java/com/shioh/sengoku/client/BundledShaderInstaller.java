package com.shioh.sengoku.client;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class BundledShaderInstaller {
    private static final String PACK_NAME = "Sengoku-BSL.zip";
    private static final String SETTINGS_NAME = PACK_NAME + ".txt";

    public static void install() {
        try {
            ModContainer mod = FabricLoader.getInstance().getModContainer("sengoku").orElse(null);
            if (mod == null) return;

            Path source = mod.findPath("shaderpacks/" + PACK_NAME).orElse(null);
            if (source == null) return;

            Path shaderDir = FabricLoader.getInstance().getGameDir().resolve("shaderpacks");
            Files.createDirectories(shaderDir);
            Path target = shaderDir.resolve(PACK_NAME);
            Path versionFile = shaderDir.resolve(PACK_NAME + ".sengoku-version");

            String current = mod.getMetadata().getVersion().getFriendlyString();
            String installed = Files.exists(versionFile) ? Files.readString(versionFile).trim() : "";

            // Only copy when missing or when the mod version changed
            if (!Files.exists(target) || !installed.equals(current)) {
                Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                Files.writeString(versionFile, current);
            }

            // Ship default settings, but never overwrite the player's own tweaks
            Path settingsSource = mod.findPath("shaderpacks/" + SETTINGS_NAME).orElse(null);
            Path settingsTarget = shaderDir.resolve(SETTINGS_NAME);
            if (settingsSource != null && !Files.exists(settingsTarget)) {
                Files.copy(settingsSource, settingsTarget);
            }
        } catch (IOException e) {
            System.err.println("[Sengoku] Failed to install bundled shader pack: " + e);
        }
    }
}