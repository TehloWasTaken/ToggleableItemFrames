package net.iamaprogrammer.toggleableitemframes.compat.modmenu.screen;

import net.iamaprogrammer.toggleableitemframes.ToggleableItemFramesClient;
import net.iamaprogrammer.toggleableitemframes.config.CoreConfig;
import net.iamaprogrammer.toggleableitemframes.config.core.ConfigUtil;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen {
    private static final int OPTION_WIDTH = 310;
    private static final int BUTTON_HEIGHT = 20;
    private static final int SPACING = 10;

    private final Screen parent;
    private final CycleButton<Boolean> showWhenHeld;
    private final CycleButton<Boolean> invisibleOnUnsupportedServers;
    private final Button cancelButton;
    private final Button saveButton;

    public ConfigScreen(Screen parent) {
        super(Component.translatable("toggleableitemframes.option.title"));
        this.parent = parent;

        CoreConfig config = ToggleableItemFramesClient.config;
        this.showWhenHeld = option("toggleableitemframes.option.desc.showinvisibleframeswhenheld",
                config.shouldShowInvisibleFramesWhenHeld());
        this.invisibleOnUnsupportedServers = option("toggleableitemframes.option.desc.invonunsuportedservers",
                config.isInvisibleIfNotSupportedByServer());
        this.cancelButton = Button.builder(Component.translatable("toggleableitemframes.option.cancel"),
                button -> this.onClose()).build();
        this.saveButton = Button.builder(Component.translatable("toggleableitemframes.option.save"),
                button -> this.saveAndClose()).build();
    }

    private static CycleButton<Boolean> option(String translationKey, boolean value) {
        return CycleButton.onOffBuilder(value)
                .create(0, 0, OPTION_WIDTH, BUTTON_HEIGHT, Component.translatable(translationKey));
    }

    @Override
    protected void init() {
        int left = (this.width - OPTION_WIDTH) / 2;
        int bottom = this.height - BUTTON_HEIGHT - SPACING;

        this.showWhenHeld.setPosition(left, SPACING * 2);
        this.invisibleOnUnsupportedServers.setPosition(left, SPACING * 3 + BUTTON_HEIGHT);
        this.cancelButton.setPosition(left, bottom);
        this.saveButton.setPosition(left + OPTION_WIDTH - this.saveButton.getWidth(), bottom);

        this.addRenderableWidget(this.showWhenHeld);
        this.addRenderableWidget(this.invisibleOnUnsupportedServers);
        this.addRenderableWidget(this.cancelButton);
        this.addRenderableWidget(this.saveButton);
    }

    private void saveAndClose() {
        CoreConfig config = new CoreConfig(this.showWhenHeld.getValue(), this.invisibleOnUnsupportedServers.getValue());
        if (ConfigUtil.save(config)) {
            ToggleableItemFramesClient.config = config;
        }
        this.onClose();
    }

    @Override
    public void onClose() {
        this.minecraft.setScreenAndShow(this.parent);
    }
}
