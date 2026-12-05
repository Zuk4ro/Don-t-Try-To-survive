package engine.graphics;

import java.util.HashMap;
import java.util.Map;

public class SpritePathsRegistry {
    private static final Map<String, String> paths = new HashMap<>();

    static {
        // --- 1. KAFLIKI TERENU (TILES) ---
        paths.put("TILE_GRASS", "assets/textures/tiles/grass.png");
        paths.put("TILE_SAND",  "assets/textures/tiles/sand.png");
        paths.put("TILE_SNOW",  "assets/textures/tiles/snow.png");
        paths.put("TILE_SWAMP", "assets/textures/tiles/swamp.png");
        paths.put("TILE_WATER", "assets/textures/tiles/water.png");

        // --- 2. ENCYCJE (ENTITIES) ---
        paths.put("PLAYER_DEFAULT", "assets/textures/entities/player_idle.png");

        // --- 3. OBIEKTY ŚWIATA (OBJECTS) ---
        paths.put("OBJ_TREE", "assets/textures/objects/tree.png");
        paths.put("OBJ_ROCK", "assets/textures/objects/rock.png");
    }

    public static String getPath(String key) {
        if (key == null) return null;
        return paths.get(key);
    }
}