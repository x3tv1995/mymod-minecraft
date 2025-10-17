package mymod.network;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record MessagePayload(byte[] data) implements CustomPayload {
    public static final Id<MessagePayload> ID = new Id<>(Identifier.of("mymod", "message"));
    public static final PacketCodec<PacketByteBuf, MessagePayload> CODEC = PacketCodec.of(
            MessagePayload::write,
            MessagePayload::new
    );

    public MessagePayload(PacketByteBuf buf) {
        this(buf.readByteArray());
    }

    private void write(PacketByteBuf buf) {
        buf.writeByteArray(data);
    }

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
