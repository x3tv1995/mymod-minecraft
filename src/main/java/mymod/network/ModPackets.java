package mymod.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import mymod.database.DatabaseManager;

public class ModPackets {
    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(MessagePayload.ID, (payload, context) -> {
            try {
                byte[] data = payload.data();
                if (data.length == 0 || data.length > 1024) return;

                MessageProto.Message msg = MessageProto.Message.parseFrom(data);
                String text = msg.getText();
                if (text == null || text.isEmpty() || text.length() > 256) return;

                context.server().execute(() -> {
                    DatabaseManager.saveMessage(context.player().getUuid(), text);
                });

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
