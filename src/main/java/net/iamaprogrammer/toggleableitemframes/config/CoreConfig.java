package net.iamaprogrammer.toggleableitemframes.config;

import net.iamaprogrammer.toggleableitemframes.ToggleableItemFrames;
import net.iamaprogrammer.toggleableitemframes.config.core.Config;

public class CoreConfig implements Config {
    private final boolean showInvisibleFramesWhenHeld;
    private final boolean invisibleIfNotSupportedByServer;

    public CoreConfig() {
        this(true, true);
    }

    public CoreConfig(boolean showInvisibleFramesWhenHeld, boolean invisibleIfNotSupportedByServer) {
        this.showInvisibleFramesWhenHeld = showInvisibleFramesWhenHeld;
        this.invisibleIfNotSupportedByServer = invisibleIfNotSupportedByServer;
    }

    public boolean shouldShowInvisibleFramesWhenHeld() {
        return this.showInvisibleFramesWhenHeld;
    }

    public boolean isInvisibleIfNotSupportedByServer() {
        return this.invisibleIfNotSupportedByServer;
    }

    @Override
    public String fileName() {
        return ToggleableItemFrames.MOD_ID;
    }
}
