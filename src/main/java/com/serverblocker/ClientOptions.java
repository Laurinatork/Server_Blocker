package com.serverblocker;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import java.util.Properties;

public final class ClientOptions {
    private static boolean cube = true;
    private static Path file() { return FabricLoader.getInstance().getConfigDir().resolve("serverblocker-ui.properties"); }
    public static boolean showCube() { return cube; }
    public static void load() {
        try {
            if (Files.exists(file())) {
                Properties p = new Properties();
                try (var in = Files.newInputStream(file())) { p.load(in); }
                cube = Boolean.parseBoolean(p.getProperty("showCube", "true"));
            }
        } catch (Exception e) { System.err.println("Einstellungen konnten nicht geladen werden: " + e); }
    }
    public static void toggleCube() {
        cube = !cube;
        try {
            Files.createDirectories(file().getParent());
            Properties p = new Properties();
            p.setProperty("showCube", Boolean.toString(cube));
            try (var out = Files.newOutputStream(file())) { p.store(out, "Server Blocker"); }
        } catch (Exception e) { System.err.println("Einstellungen konnten nicht gespeichert werden: " + e); }
    }
}