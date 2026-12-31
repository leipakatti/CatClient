package gg.catclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.*;

public final class CatData {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("catclient.json");
    public static int points = 0;
    public static String equipped = "none";
    public static boolean hudLogo = true;

    private static class Save { int points; String equipped; boolean hudLogo; }
    public static void load() {
        try {
            if (Files.exists(FILE)) {
                Save s = GSON.fromJson(Files.readString(FILE), Save.class);
                if (s != null) { points = Math.max(0, s.points); equipped = s.equipped == null ? "none" : s.equipped; hudLogo = s.hudLogo; }
            }
        } catch (Exception ignored) {}
    }
    public static void save() {
        try {
            Save s = new Save(); s.points = points; s.equipped = equipped; s.hudLogo = hudLogo;
            Files.createDirectories(FILE.getParent()); Files.writeString(FILE, GSON.toJson(s));
        } catch (Exception ignored) {}
    }
    public static void addPoint() { points++; save(); }
    public static boolean buy(String id, int price) {
        if (points < price) return false;
        points -= price; equipped = id; save(); return true;
    }
    private CatData() {}
}
