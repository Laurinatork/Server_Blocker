package com.serverblocker;

import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ListScreen extends Screen {
    private final Screen parent;
    private final Button[] remove = new Button[4];
    private final Button[] names = new Button[4];
    private EditBox address;
    private Button previous, next;
    private int page, top, left;

    public ListScreen(Screen parent) {
        super(Component.literal("Serverliste"));
        this.parent = parent;
    }

    @Override protected void init() {
        left = width / 2 - 110;
        top = Math.max(24, height / 2 - 102);
        address = new EditBox(font, left, top + 18, 146, 20, Component.literal("Adresse"));
        address.setMaxLength(255);
        address.setHint(Component.literal("IP oder Domain"));
        addRenderableWidget(address);
        addRenderableWidget(Button.builder(Component.literal("Hinzufügen"), b -> add())
            .bounds(left + 150, top + 18, 70, 20).build());
        for (int i = 0; i < 4; i++) {
            final int slot = i;
            int y = top + 48 + i * 22;
            names[i] = addRenderableWidget(Button.builder(Component.empty(), b -> {
                List<String> entries = LocalList.all();
                int index = page * 4 + slot;
                if (index < entries.size() && minecraft != null)
                    minecraft.setScreen(new ReminderScreen(this, entries.get(index)));
            })
                .bounds(left, y, 150, 20).build());
            remove[i] = addRenderableWidget(Button.builder(Component.literal("Entfernen"), b -> {
                List<String> entries = LocalList.all();
                int index = page * 4 + slot;
                if (index < entries.size()) LocalList.remove(entries.get(index));
                updateRows();
            }).bounds(left + 154, y, 66, 20).build());
        }
        previous = addRenderableWidget(Button.builder(Component.literal("<"), b -> { page--; updateRows(); })
            .bounds(left, top + 140, 28, 20).build());
        next = addRenderableWidget(Button.builder(Component.literal(">"), b -> { page++; updateRows(); })
            .bounds(left + 192, top + 140, 28, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Fertig"), b -> onClose())
            .bounds(left + 60, top + 166, 100, 20).build());
        updateRows();
        setInitialFocus(address);
    }

    private void add() {
        String value = address.getValue().strip();
        if (value.isEmpty()) return;
        LocalList.add(value);
        address.setValue("");
        page = Math.max(0, LocalList.all().indexOf(value) / 4);
        updateRows();
    }

    private void updateRows() {
        List<String> entries = LocalList.all();
        int last = Math.max(0, (entries.size() - 1) / 4);
        page = Math.max(0, Math.min(page, last));
        for (int i = 0; i < 4; i++) {
            int index = page * 4 + i;
            boolean visible = index < entries.size();
            names[i].visible = visible;
            remove[i].visible = visible;
            if (visible) names[i].setMessage(Component.literal(font.plainSubstrByWidth(entries.get(index), 132)));
        }
        previous.active = page > 0;
        next.active = page < last;
    }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, title, width / 2, top, 0xFFFFFFFF);
    }

    @Override public boolean keyPressed(int key, int scan, int mods) {
        if ((key == 257 || key == 335) && address != null && address.isFocused()) {
            add(); return true;
        }
        return super.keyPressed(key, scan, mods);
    }

    @Override public void onClose() { if (minecraft != null) minecraft.setScreen(parent); }
}