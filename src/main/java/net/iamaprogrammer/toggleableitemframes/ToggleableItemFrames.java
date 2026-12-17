package net.iamaprogrammer.toggleableitemframes;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.iamaprogrammer.toggleableitemframes.networking.packets.ModVersionPacket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ToggleableItemFrames implements ModInitializer {
	public static final String MOD_ID = "toggleableitemframes";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		PayloadTypeRegistry.serverboundPlay().register(ModVersionPacket.TYPE, ModVersionPacket.CODEC);
		PayloadTypeRegistry.clientboundPlay().register(ModVersionPacket.TYPE, ModVersionPacket.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(ModVersionPacket.TYPE,
				(payload, context) -> context.responseSender().sendPacket(payload));
	}
}
