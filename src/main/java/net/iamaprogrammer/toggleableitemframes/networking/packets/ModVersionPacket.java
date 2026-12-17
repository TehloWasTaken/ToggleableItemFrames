package net.iamaprogrammer.toggleableitemframes.networking.packets;

import io.netty.buffer.ByteBuf;
import net.iamaprogrammer.toggleableitemframes.ToggleableItemFrames;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ModVersionPacket(String version) implements CustomPacketPayload {
    public static final Type<ModVersionPacket> TYPE = new Type<>(Identifier.fromNamespaceAndPath(
            ToggleableItemFrames.MOD_ID, ToggleableItemFrames.MOD_ID + "_version_identifier"));
    public static final StreamCodec<ByteBuf, ModVersionPacket> CODEC = ByteBufCodecs.STRING_UTF8
            .map(ModVersionPacket::new, ModVersionPacket::version);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
