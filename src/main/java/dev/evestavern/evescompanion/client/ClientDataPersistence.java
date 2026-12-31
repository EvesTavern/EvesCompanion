package dev.evestavern.evescompanion.client;

import dev.evestavern.evescompanion.CompanionMod;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

// this actually should be just datapersistence and not client specifically
public class ClientDataPersistence {
    public static final Path gameLocalPath = FMLPaths.GAMEDIR.get().resolve("local");
    public static final Path localCompanionPath = gameLocalPath.resolve(CompanionMod.MODID);

    private final Path filePath;

    public ClientDataPersistence(String fileName) {
        filePath = localCompanionPath.resolve(fileName);
    }

    public void Save() {
    }
}
