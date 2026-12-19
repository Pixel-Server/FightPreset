package dev.fightpreset.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import dev.fightpreset.FightPresetClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class PresetStore {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type LIST_TYPE = new TypeToken<List<Preset>>() {}.getType();
    private final List<Preset> presets = new ArrayList<>();
    private int activeIndex = -1;
    private final Path file = MinecraftClient.getInstance().runDirectory.toPath()
            .resolve("config").resolve("fightpreset.json");

    public void load() {
        try {
            Files.createDirectories(file.getParent());
            if (Files.exists(file)) {
                List<Preset> loaded = GSON.fromJson(Files.readString(file), LIST_TYPE);
                if (loaded != null) presets.addAll(loaded);
            }
        } catch (Exception e) { FightPresetClientLog.error("Could not load presets", e); }
    }

    public void save() {
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, GSON.toJson(presets, LIST_TYPE));
        } catch (IOException e) { FightPresetClientLog.error("Could not save presets", e); }
    }

    public List<Preset> all() { return presets; }
    public Preset activePreset() {
        return activeIndex >= 0 && activeIndex < presets.size() ? presets.get(activeIndex) : null;
    }
    public void activate(int index) { activeIndex = index; }
    public void add(Preset preset) { presets.add(preset); activeIndex = presets.size() - 1; save(); }
    public void delete(int index) {
        if (index >= 0 && index < presets.size()) presets.remove(index);
        activeIndex = presets.isEmpty() ? -1 : Math.min(activeIndex, presets.size() - 1);
        save();
    }
    public void captureCurrentInventory(String name, String iconId) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.player.currentScreenHandler == null) return;
        Preset preset = new Preset(name, iconId);
        List<Slot> slots = client.player.currentScreenHandler.slots;
        // Player inventory slots are the last 36 slots in standard player/container handlers.
        int start = Math.max(0, slots.size() - 36);
        for (int i = 0; i < 36 && start + i < slots.size(); i++) {
            ItemStack stack = slots.get(start + i).getStack();
            if (!stack.isEmpty()) preset.slots.add(new Preset.Slot(i, stack));
        }
        add(preset);
    }
}
