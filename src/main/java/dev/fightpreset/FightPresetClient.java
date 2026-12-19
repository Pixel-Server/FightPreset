package dev.fightpreset;

import dev.fightpreset.config.PresetStore;
import dev.fightpreset.gui.PresetManagerScreen;
import dev.fightpreset.mixin.HandledScreenAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class FightPresetClient implements ClientModInitializer {
    public static final String MOD_ID = "fightpreset";
    public static final PresetStore STORE = new PresetStore();
    public static boolean overlayEnabled = true;
    private static KeyBinding toggleKey;
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        STORE.load();
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fightpreset.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H,
                KeyBinding.Category.create(Text.literal("FightPreset"))));
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fightpreset.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.create(Text.literal("FightPreset"))));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                overlayEnabled = !overlayEnabled;
                if (client.player != null) client.player.sendMessage(
                        Text.literal("FightPreset: " + (overlayEnabled ? "ON" : "OFF")), true);
            }
            while (menuKey.wasPressed()) {
                if (client.player != null) client.setScreen(new PresetManagerScreen());
            }
        });
    }

    public static boolean shouldDrawOverlay() {
        return overlayEnabled && STORE.activePreset() != null;
    }
}
