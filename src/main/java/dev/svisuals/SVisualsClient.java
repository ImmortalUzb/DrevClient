package dev.svisuals;
import dev.svisuals.config.ConfigManager;
import dev.svisuals.gui.ClickGuiScreen;
import dev.svisuals.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class SVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "svisuals";
    public static final ModuleManager MODULES = new ModuleManager();
    public static final ConfigManager CONFIG = new ConfigManager();
    private KeyMapping openGui;
    @Override public void onInitializeClient() {
        MODULES.registerDefaults();
        CONFIG.load(MODULES);
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.svisuals.open_gui", GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) if (client.screen == null) client.setScreen(new ClickGuiScreen());
        });
        Runtime.getRuntime().addShutdownHook(new Thread(() -> CONFIG.save(MODULES)));
    }
}
