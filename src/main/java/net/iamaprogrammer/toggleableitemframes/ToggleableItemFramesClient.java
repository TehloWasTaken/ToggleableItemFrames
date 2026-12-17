package net.iamaprogrammer.toggleableitemframes;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.iamaprogrammer.toggleableitemframes.config.CoreConfig;
import net.iamaprogrammer.toggleableitemframes.config.core.ConfigUtil;
import net.iamaprogrammer.toggleableitemframes.event.ClientDisconnectEventHandler;
import net.iamaprogrammer.toggleableitemframes.event.ClientPlayEventHandler;
import net.iamaprogrammer.toggleableitemframes.networking.packets.ModVersionPacket;

public class ToggleableItemFramesClient implements ClientModInitializer {
    public static boolean serverSupported = false;
    public static CoreConfig config;

    @Override
    public void onInitializeClient() {
        config = ConfigUtil.loadOrCreate(new CoreConfig(), CoreConfig.class);

        ClientPlayConnectionEvents.JOIN.register(new ClientPlayEventHandler());
        ClientPlayConnectionEvents.DISCONNECT.register(new ClientDisconnectEventHandler());

        ClientPlayNetworking.registerGlobalReceiver(ModVersionPacket.TYPE, (payload, context) -> serverSupported = true);
    }
}
