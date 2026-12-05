package engine.graphics;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

public class TextureCache {
    private static final Map<String, BufferedImage> cache = new HashMap<>();

    public static void loadAll() {
        System.out.println("[CACHE] Ładowanie wszystkich tekstur izometrycznych do pamięci RAM...");
        load("TILE_GRASS", SpritePathsRegistry.getPath("TILE_GRASS"));
        load("TILE_SAND",  SpritePathsRegistry.getPath("TILE_SAND"));
        load("TILE_SNOW",  SpritePathsRegistry.getPath("TILE_SNOW"));
        load("TILE_SWAMP", SpritePathsRegistry.getPath("TILE_SWAMP"));
        load("TILE_WATER", SpritePathsRegistry.getPath("TILE_WATER"));
        load("PLAYER_DEFAULT", SpritePathsRegistry.getPath("PLAYER_DEFAULT"));
        load("OBJ_TREE", SpritePathsRegistry.getPath("OBJ_TREE"));
        load("OBJ_ROCK", SpritePathsRegistry.getPath("OBJ_ROCK"));
        System.out.println("[CACHE] Wszystkie tekstury zostały załadowane pomyślnie.");
    }

    private static void load(String key, String path) {
        if (path == null) return;
        BufferedImage img = TextureLoader.loadTexture(path);
        if (img != null) {
            cache.put(key, img);
        }
    }

    public static BufferedImage get(String key) {
        return cache.get(key);
    }
}