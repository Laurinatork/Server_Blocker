package com.serverblocker;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class LocalList {
    private static final Gson JSON = new Gson();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("serverblocker-local.json");
    private static final List<String> entries = new ArrayList<>();
    public static List<String> all() { return List.copyOf(entries); }
    public static void load() {
        entries.clear();
        try {
            if (Files.exists(FILE)) {
                List<String> saved = JSON.fromJson(Files.readString(FILE), new TypeToken<List<String>>() {}.getType());
                if (saved != null) for (String value : saved) if (value != null && !value.isBlank() && !entries.contains(value)) entries.add(value);
            }
        } catch (Exception e) { System.err.println("Liste konnte nicht geladen werden: " + e); }
    }
    public static void add(String value) {
        value = value.strip();
        if (!value.isEmpty() && !entries.contains(value)) { entries.add(value); save(); }
    }
    public static void remove(String value) { entries.remove(value); save(); }
    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, JSON.toJson(entries));
        } catch (Exception e) { System.err.println("Liste konnte nicht gespeichert werden: " + e); }
    }
}
