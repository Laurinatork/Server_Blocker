package com.serverblocker;
import com.terraformersmc.modmenu.api.ModMenuApi;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ModMenuIntegration implements ModMenuApi {
    @Override public ConfigScreenFactory<?> getModConfigScreenFactory() { return Settings::new; }
    private static final class Settings extends Screen {
        private final Screen parent;
        Settings(Screen parent) { super(Component.literal("Server Blocker – Einstellungen")); this.parent = parent; }
        @Override protected void init() {
            addRenderableWidget(Button.builder(label(), b -> { ClientOptions.toggleCube(); b.setMessage(label()); })
                .bounds(width / 2 - 100, height / 2 - 24, 200, 20).build());
            addRenderableWidget(Button.builder(Component.literal("Serverliste"), b -> minecraft.setScreen(new ListScreen(this)))
                .bounds(width / 2 - 100, height / 2, 200, 20).build());
            addRenderableWidget(Button.builder(Component.literal("Zurück"), b -> onClose())
                .bounds(width / 2 - 100, height / 2 + 24, 200, 20).build());
        }
        private Component label() { return Component.literal("Barrier-Animation: " + (ClientOptions.showCube() ? "An" : "Aus")); }
        @Override public void render(GuiGraphics g, int x, int y, float d) {
            super.render(g, x, y, d);
            g.drawCenteredString(font, title, width / 2, height / 2 - 55, 0xFFFFFFFF);
        }
        @Override public void onClose() { if (minecraft != null) minecraft.setScreen(parent); }
    }
}