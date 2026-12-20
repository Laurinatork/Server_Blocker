package com.serverblocker;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import java.util.List;

public final class ListScreen extends Screen {
    private final Screen parent;
    private EditBox input;
    private boolean refreshPending;
    @Override public void tick() {
        super.tick();
        if (refreshPending) {
            refreshPending = false;
            rebuildWidgets();
        }
    }
    private int page, x, y, panelHeight, count;
    public ListScreen(Screen parent) { super(Component.literal("Server-Sperre")); this.parent = parent; }
    @Override protected void init() {
        x = (width - 230) / 2;
        panelHeight = Math.min(210, height - 20);
        y = (height - panelHeight) / 2;
        input = new EditBox(font, x + 12, y + 28, 132, 20, Component.literal("Adresse"));
        input.setHint(Component.literal("IP oder Domain..."));
        input.setMaxLength(255);
        addRenderableWidget(input);
        addRenderableWidget(Button.builder(Component.literal("Blocken"), b -> {
            LocalList.add(input.getValue()); input.setValue(""); refreshPending = true;
        }).bounds(x + 150, y + 28, 68, 20).build());
        List<String> entries = LocalList.all();
        count = Math.max(1, (panelHeight - 86) / 24);
        page = Math.max(0, Math.min(page, Math.max(0, (entries.size() - 1) / count)));
        for (int i = page * count; i < Math.min(entries.size(), (page + 1) * count); i++) {
            String entry = entries.get(i);
            int row = y + 54 + (i % count) * 24;
            addRenderableWidget(Button.builder(Component.literal("Freigeben"), b -> {
                LocalList.remove(entry); refreshPending = true;
            }).bounds(x + 148, row, 70, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("<"), b -> { page--; refreshPending = true; })
            .bounds(x + 12, y + panelHeight - 26, 28, 20).build()).active = page > 0;
        addRenderableWidget(Button.builder(Component.literal(">"), b -> { page++; refreshPending = true; })
            .bounds(x + 190, y + panelHeight - 26, 28, 20).build()).active = (page + 1) * count < entries.size();
        addRenderableWidget(Button.builder(Component.literal("Fertig"), b -> onClose())
            .bounds(x + 65, y + panelHeight - 26, 100, 20).build());
        setInitialFocus(input);
    }
    @Override public void renderBackground(GuiGraphics g, int mx, int my, float delta) {
        super.renderBackground(g, mx, my, delta);
        Ui.panel(g, x, y, 230, panelHeight);
        g.drawCenteredString(font, "Server-Sperre", width / 2, y + 12, 0x404040);
        List<String> entries = LocalList.all();
        for (int i = page * count; i < Math.min(entries.size(), (page + 1) * count); i++) {
            int row = y + 54 + (i % count) * 24;
            Ui.slot(g, x + 12, row, 206, 22);
            g.drawString(font, font.plainSubstrByWidth(entries.get(i), 128), x + 16, row + 6, 0xFFFFFF);
        }
        BarrierCube.renderFloating(g, width / 2 - 24, y - 42, 1);
    }
    @Override public void onClose() { if (minecraft != null) minecraft.setScreen(parent); }
    @Override public boolean keyPressed(int key, int scan, int mods) {
        if ((key == 257 || key == 335) && input.isFocused()) {
            LocalList.add(input.getValue()); input.setValue(""); refreshPending = true; return true;
        }
        return super.keyPressed(key, scan, mods);
    }
}