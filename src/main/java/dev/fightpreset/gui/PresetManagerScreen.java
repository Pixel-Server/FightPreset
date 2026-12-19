package dev.fightpreset.gui;

import dev.fightpreset.FightPresetClient;
import dev.fightpreset.config.Preset;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

public final class PresetManagerScreen extends Screen {
    private TextFieldWidget nameField;
    private int selected = -1;

    public PresetManagerScreen() { super(Text.literal("FightPreset Manager")); }

    @Override
    protected void init() {
        int cx = width / 2;
        nameField = new TextFieldWidget(textRenderer, cx - 100, height / 2 - 70, 200, 20, Text.literal("Preset name"));
        nameField.setPlaceholder(Text.literal("Preset name"));
        addDrawableChild(nameField);
        addDrawableChild(ButtonWidget.builder(Text.literal("Save current inventory"), b -> {
            String name = nameField.getText().isBlank() ? "My Preset" : nameField.getText();
            FightPresetClient.STORE.captureCurrentInventory(name, "minecraft:diamond_sword");
            close();
        }).dimensions(cx - 100, height / 2 - 40, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Activate selected"), b -> {
            if (selected >= 0) FightPresetClient.STORE.activate(selected);
            close();
        }).dimensions(cx - 100, height / 2 - 12, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Delete selected"), b -> {
            if (selected >= 0) FightPresetClient.STORE.delete(selected);
            selected = -1;
            clearAndInit();
        }).dimensions(cx - 100, height / 2 + 16, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(cx - 100, height / 2 + 48, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFF);
        int y = 55;
        for (int i = 0; i < FightPresetClient.STORE.all().size(); i++) {
            Preset p = FightPresetClient.STORE.all().get(i);
            int color = i == selected ? 0xFF55FF55 : 0xFFFFFFFF;
            context.drawTextWithShadow(textRenderer, (i == selected ? "> " : "") + p.name, width / 2 - 100, y, color);
            y += 14;
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseY >= 55 && mouseY < 55 + FightPresetClient.STORE.all().size() * 14) {
            selected = Math.max(0, Math.min(FightPresetClient.STORE.all().size() - 1, (int)((mouseY - 55) / 14)));
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
