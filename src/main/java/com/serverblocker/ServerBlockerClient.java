package com.serverblocker;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;

public final class ServerBlockerClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        LocalList.load();
        ClientOptions.load();
        ClientSmokeTest.register();
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof TitleScreen) {
                Screens.getButtons(screen).add(Button.builder(Component.literal("Server blockieren"),
                    button -> client.setScreen(new ListScreen(screen))).bounds(6, 6, 150, 20).build());
            }
        });
    }
}