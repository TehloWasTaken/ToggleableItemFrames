package net.iamaprogrammer.toggleableitemframes.event;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.loader.api.FabricLoader;
import net.iamaprogrammer.toggleableitemframes.ToggleableItemFrames;
import net.iamaprogrammer.toggleableitemframes.ToggleableItemFramesClient;
import net.iamaprogrammer.toggleableitemframes.networking.packets.ModVersionPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;

public class ClientPlayEventHandler implements ClientPlayConnectionEvents.Join {
    private static final String MOD_VERSION = FabricLoader.getInstance().getModContainer(ToggleableItemFrames.MOD_ID)
            .orElseThrow().getMetadata().getVersion().getFriendlyString();

    @Override
    public void onPlayReady(ClientPacketListener handler, PacketSender sender, Minecraft client) {
        if (client.hasSingleplayerServer()) {
            ToggleableItemFramesClient.serverSupported = true;
        } else {
            sender.sendPacket(new ModVersionPacket(MOD_VERSION));
        }
    }
}
