package dev.evestavern.evescompanion.client;

import dev.evestavern.evescompanion.client.gui.GenderStartScreen;
import dev.evestavern.evescompanion.client.gui.InitialStartScreenBase;
import dev.evestavern.evescompanion.client.gui.IrisStartScreen;

import java.util.function.Supplier;

public enum InitialStartScreens {
    NONE("none", null);
    // ! these throw exceptions if mod isnt loaded, we need to figure out how to handle that properly, reflection?
    /*GENDER("wildfire_gender", GenderStartScreen::new),
    IRIS_SHADERS("iris", IrisStartScreen::new);*/

    private final String requiredMod;
    private final Supplier<InitialStartScreenBase> constructor;

    InitialStartScreens(String requiredMod, Supplier<InitialStartScreenBase> constructor) {
        this.requiredMod = requiredMod;
        this.constructor = constructor;
    }

    public String getRequiredMod() {
        return requiredMod;
    }

    public Supplier<InitialStartScreenBase> getConstructor() {
        return constructor;
    }
}
