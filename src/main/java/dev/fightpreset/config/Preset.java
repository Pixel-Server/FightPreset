package dev.fightpreset.config;

import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public final class Preset {
    public String name;
    public String iconId;
    public List<Slot> slots = new ArrayList<>();

    public Preset(String name, String iconId) {
        this.name = name;
        this.iconId = iconId;
    }

    public static final class Slot {
        public int index;
        public String itemId;
        public int count;

        public Slot() {}
        public Slot(int index, ItemStack stack) {
            this.index = index;
            this.itemId = Registries.ITEM.getId(stack.getItem()).toString();
            this.count = stack.getCount();
        }

        public ItemStack stack() {
            Identifier id = Identifier.tryParse(itemId);
            if (id == null || !Registries.ITEM.containsId(id)) return ItemStack.EMPTY;
            return new ItemStack(Registries.ITEM.get(id), Math.max(1, count));
        }
    }
}
