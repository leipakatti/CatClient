package gg.catclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class CatClient implements ClientModInitializer {
    public static final String BRAND = "CAT";
    private static KeyBinding menuKey;
    private static long ticks = 0;

    @Override public void onInitializeClient() {
        CatData.load();
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.catclient.open_menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.catclient"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) client.setScreen(new CatMenuScreen());
            if (client.player != null && !client.isPaused()) {
                ticks++;
                if (ticks >= 1200) { ticks = 0; CatData.addPoint(); }
            }
        });
    }
}
