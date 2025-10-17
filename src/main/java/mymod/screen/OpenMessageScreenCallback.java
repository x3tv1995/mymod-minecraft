package mymod.screen;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class OpenMessageScreenCallback {
    private static final String KEY_CATEGORY = "key.categories.misc";
    private static final String KEY_TRANSLATION = "key.techreborn.suitNightVision";
    private static boolean messageScreenScheduled = false;

    public static KeyBinding suitNightVisionKey;

    public static void register() {
        suitNightVisionKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(KEY_TRANSLATION, InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_N, KEY_CATEGORY)
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (suitNightVisionKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.execute(() -> {
                        if (client.currentScreen == null) {
                            client.setScreen(new MessageScreen());
                        }
                    });
                }
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            messageScreenScheduled = false;
        });
    }
}
