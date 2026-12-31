package dev.evestavern.evescompanion.client.gui;

import dev.evestavern.evescompanion.client.ClientConfig;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.api.v0.IrisApi;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;

public class IrisStartScreen extends InitialStartScreenBase {
    public IrisStartScreen() {
        super(Component.translatable("cozycritterscompanion.gui.initialstartscreen.iris.title"));
    }

    @Override
    protected void init() {
        // X, Y, WIDTH, HEIGHT, COMPONENT, FONT
        addRenderableWidget(new StringWidget(width / 2 - 75, height / 2 - 25, 150, 20, Component.literal("Shaders?"), font));

        addRenderableWidget(Button.builder(Component.literal("Yes"), press -> {
            if (!ClientConfig.DEFAULT_SHADER_PACK_TO_USE.get().isEmpty()) // if left blank it should apply whatever has been set in iris.properties by default
                Iris.getIrisConfig().setShaderPackName(ClientConfig.DEFAULT_SHADER_PACK_TO_USE.get());
            IrisApi.getInstance().getConfig().setShadersEnabledAndApply(true);
        }).bounds(width / 2 - 45, height / 2, 30, 20).build());

        addRenderableWidget(Button.builder(Component.literal("No"), press -> {
            IrisApi.getInstance().getConfig().setShadersEnabledAndApply(false);
        }).bounds(width / 2 + 15, height / 2, 30, 20).build());
    }
}
