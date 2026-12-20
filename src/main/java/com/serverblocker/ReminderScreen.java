package com.serverblocker;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ReminderScreen extends Screen {
    private final Screen parent;
    private final String address;

    public ReminderScreen(Screen parent, String address) {
        super(Component.literal("Kurze Erinnerung"));
        this.parent = parent;
        this.address = address;
    }

    @Override protected void init() {
        addRenderableWidget(Button.builder(Component.literal("Verstanden"), b -> onClose())
            .bounds(width / 2 - 60, height / 2 + 34, 120, 20).build());
    }

    @Override public void render(GuiGraphics g, int x, int y, float delta) {
        super.render(g, x, y, delta);
        g.drawCenteredString(font, title, width / 2, height / 2 - 38, 0xFFFFFFFF);
        g.drawCenteredString(font, font.plainSubstrByWidth(address, Math.max(20, width - 32)),
            width / 2, height / 2 - 18, 0xFF56E5CE);
        g.drawCenteredString(font, "Du hast diesen Server auf deine Erinnerungsliste gesetzt.",
            width / 2, height / 2 + 2, 0xFFFFFFFF);
    }

    @Override public void onClose() { if (minecraft != null) minecraft.setScreen(parent); }
}