package dev.evestavern.evescompanion.client;

import dev.evestavern.evescompanion.CompanionMod;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

// copy all files from (game)/defaultconfigs/evescompanion/defaults into their correct directory (if they dont exist already)
// yes configured defaults mod already exists but i wanna do custom
public class DefaultOptions {
    private static final Path gamePath = FMLPaths.GAMEDIR.get();
    private static final Path localMarker = gamePath.resolve("local")
            .resolve(CompanionMod.MODID)
            .resolve("configuredMarker");
    private static final Path customDefaults = gamePath.resolve("defaultconfigs")
            .resolve(CompanionMod.MODID)
            .resolve("defaults");

    public static void Initialize() {
        // make sure directory exists
        boolean mkdir = customDefaults.toFile().mkdir();
    }
}
