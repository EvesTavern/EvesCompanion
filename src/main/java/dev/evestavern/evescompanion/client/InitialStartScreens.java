package dev.evestavern.evescompanion.client;

import dev.evestavern.evescompanion.client.gui.InitialStartScreenBase;

import java.lang.reflect.InvocationTargetException;

// ? No clue if reflection is the play here, but you cannot directly reference the class due to Exception when mod not loaded
public enum InitialStartScreens {
    GENDER("wildfire_gender", "dev.evestavern.evescompanion.client.gui.GenderStartScreen"),
    IRIS_SHADERS("iris", "dev.evestavern.evescompanion.client.gui.IrisStartScreen");

    private final String requiredMod;
    private final String screenClass;
    
    InitialStartScreens(String requiredMod, String screenClass) {
        this.requiredMod = requiredMod;
        this.screenClass = screenClass;
    }

    public String getRequiredMod() {
        return requiredMod;
    }

    public InitialStartScreenBase createScreen() {
        try {
            Class<?> clazz = Class.forName(screenClass);
            return (InitialStartScreenBase)clazz.getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e); // java what the fuck
        }
    }
}
