package engine.graphics;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;

public class TextureLoader {
    // Pamięć podręczna przechowująca załadowane już obrazy
    private static final Map<String, BufferedImage> textureCache = new HashMap<>();

    /**
     * Ładuje teksturę z podanej ścieżki lub zwraca ją z pamięci RAM, jeśli została już załadowana.
     */
    public static BufferedImage loadTexture(String path) {
        if (path == null) {
            return null;
        }

        // Jeśli obrazek jest już w pamięci RAM, zwracamy go natychmiast
        if (textureCache.containsKey(path)) {
            return textureCache.get(path);
        }

        try {
            File file = new File(path);
            if (file.exists()) {
                BufferedImage image = ImageIO.read(file);
                // Zapisujemy w pamięci podręcznej na przyszłość
                textureCache.put(path, image);
                System.out.println("[TextureLoader] Pomyslnie zaladowano asset: " + path);
                return image;
            } else {
                System.err.println("[TextureLoader] Plik nie istnieje pod sciezka: " + path);
            }
        } catch (IOException e) {
            System.err.println("[TextureLoader] Blad wejscia/wyjscia podczas ladowania: " + path);
            e.printStackTrace();
        }

        // Zapisujemy null, aby uniknąć ciągłego szukania nieistniejącego pliku na dysku
        textureCache.put(path, null);
        return null;
    }

    /**
     * Opcjonalna metoda do wcześniejszego załadowania kluczowych assetów na starcie gry.
     */
    public static void preloadTextures() {
        System.out.println("[TextureLoader] Rozpoczynanie wstepnego ladowania tekstur do pamieci RAM...");
        loadTexture(SpritePathsRegistry.getPath("TILE_GRASS"));
        loadTexture(SpritePathsRegistry.getPath("TILE_SAND"));
        loadTexture(SpritePathsRegistry.getPath("TILE_SNOW"));
        loadTexture(SpritePathsRegistry.getPath("TILE_SWAMP"));
        loadTexture(SpritePathsRegistry.getPath("TILE_WATER"));
        loadTexture(SpritePathsRegistry.getPath("PLAYER_DEFAULT"));
    }
}