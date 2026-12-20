package com.serverblocker;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;

public final class ClientSmokeTest {
    private static int ticks;
    public static void register() {
        if (!"1".equals(System.getenv("SERVERBLOCKER_SMOKE"))) return;
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            try {
                ticks++;
                if (ticks == 100) client.setScreen(new ListScreen(null));
                if (ticks == 120) {
                    if (!(client.screen instanceof ListScreen screen)) throw new AssertionError("Menü fehlt");
                    EditBox field = (EditBox) screen.children().stream().filter(w -> w instanceof EditBox).findFirst().orElseThrow();
                    field.setValue("smoke.example");
                    Button add = (Button) screen.children().stream().filter(w -> w instanceof Button b && b.getMessage().getString().equals("Hinzufügen")).findFirst().orElseThrow();
                    add.onPress();
                    if (!LocalList.all().contains("smoke.example")) throw new AssertionError("Eintrag fehlt");
                }
                if (ticks == 160) {
                    if (!(client.screen instanceof ListScreen screen)) throw new AssertionError("Menü geschlossen");
                    Button remove = (Button) screen.children().stream().filter(w -> w instanceof Button b && b.visible && b.getMessage().getString().equals("Entfernen")).findFirst().orElseThrow();
                    remove.onPress();
                    if (LocalList.all().contains("smoke.example")) throw new AssertionError("Eintrag nicht entfernt");
                }
                if (ticks == 200) { System.out.println("SERVERBLOCKER_SMOKE_OK"); System.exit(0); }
            } catch (Throwable failure) { failure.printStackTrace(); System.exit(1); }
        });
    }
}