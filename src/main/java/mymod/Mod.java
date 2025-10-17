package mymod;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import mymod.database.DatabaseManager;
import mymod.network.MessagePayload;
import mymod.network.ModPackets;
import mymod.screen.OpenMessageScreenCallback;
import net.fabricmc.loader.api.FabricLoader;

public class Mod implements ModInitializer {
    @Override
    public void onInitialize() {

        PayloadTypeRegistry.playC2S().register(MessagePayload.ID, MessagePayload.CODEC);
        DatabaseManager.init();
        System.out.println("Иницилизоровал БД");
        ModPackets.register();
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            OpenMessageScreenCallback.register();
        }
    }
}