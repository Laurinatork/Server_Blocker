package com.serverblocker;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.List;

public final class ListScreen extends Screen {
    private final Screen parent;
    private final List<Button> rows = new ArrayList<>();
    private EditBox input;
    private int page, x, y, capacity;
    private Button previous, next;

    public ListScreen(Screen parent) {
        super(Component.literal("Serverliste"));
        this.parent = parent;
    }

    @Override protected void init() {
        x = (width - 230) / 2;
        y = Math.max(28, (height - 210) / 2);
        capacity = Math.max(1, (Math.min(height - 8, y + 210) - y - 86) / 24);
        rows.clear();
        input = new EditBox(font, x + 12, y + 28, 132, 20, Component.literal("Adresse"));
        input.setMaxLength(255);
        input.setHint(Component.literal("IP oder Domain..."));
        addRenderableWidget(input);
        addRenderableWidget(Button.builder(Component.literal("Hinzufügen"), b -> add())
            .bounds(x + 148, y + 28, 70, 20).build());
        for (int i = 0; i < capacity; i++) {
            final int index = i;
            rows.add(addRenderableWidget(Button.builder(Component.literal("Entfernen"), b -> {
                List<String> entries = LocalList.all();
                int position = page * capacity + index;
                if (position < entries.size()) LocalList.remove(entries.get(position));
                refresh();
            }).bounds(x + 148, y + 54 + i * 24, 70, 20).build()));
        }
        int footer = y + 54 + capacity * 24 + 6;
        previous = addRenderableWidget(Button.builder(Component.literal("<"), b -> { page--; refresh(); })
            .bounds(x + 12, footer, 28, 20).build());
        next = addRenderableWidget(Button.builder(Component.literal(">"), b -> { page++; refresh(); })
            .bounds(x + 190, footer, 28, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Fertig"), b -> onClose())
            .bounds(x + 65, footer, 100, 20).build());
        refresh();
        setInitialFocus(input);
    }

    private void add() {
        LocalList.add(input.getValue());
        input.setValue("");
        page = 0;
        refresh();
    }

    private void refresh() {
        List<String> entries = LocalList.all();
        int last = Math.max(0, (entries.size() - 1) / capacity);
        page = Math.max(0, Math.min(page, last));
        for (int i = 0; i < rows.size(); i++) rows.get(i).visible = page * capacity + i < entries.size();
        previous.active = page > 0;
        next.active = page < last;
    }

    @Override public void renderBackground(GuiGraphics g, int mx, int my, float delta) {
        super.renderBackground(g, mx, my, delta);
        int panelHeight = 86 + capacity * 24;
        Ui.panel(g, x, y, 230, panelHeight);
        g.drawCenteredString(font, "Lokale Serverliste", width / 2, y + 10, 0x404040);
        List<String> entries = LocalList.all();
        for (int i = 0; i < capacity; i++) {
            int index = page * capacity + i;
            if (index >= entries.size()) break;
            int row = y + 54 + i * 24;
            Ui.slot(g, x + 12, row, 206, 22);
            g.drawString(font, font.plainSubstrByWidth(entries.get(index), 126), x + 16, row + 6, 0xFFFFFFFF);
        }
        if (ClientOptions.showCube()) BarrierCube.renderFloating(g, width / 2 - 24, y - 44, 1);
    }

    @Override public boolean keyPressed(int key, int scan, int mods) {
        if ((key == 257 || key == 335) && input != null && input.isFocused()) { add(); return true; }
        return super.keyPressed(key, scan, mods);
    }
    @Override public void onClose() { if (minecraft != null) minecraft.setScreen(parent); }
}