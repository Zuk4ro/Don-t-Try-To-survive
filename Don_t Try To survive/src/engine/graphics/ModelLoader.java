package engine.graphics;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class ModelLoader {
    private final Map<String, String> objectDefinitions = new HashMap<>();

    /**
     * Laduje definicje metadanych obiektow ze struktur plikowych zewnetrznych.
     */
    public void loadDefinitions(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("#") || line.trim().isEmpty()) continue;
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    objectDefinitions.put(parts[0].trim(), parts[1].trim());
                    System.out.println("[ModelLoader] Zarejestrowano model obiektu: " + parts[0]);
                }
            }
        } catch (Exception e) {
            System.err.println("[ModelLoader] Blad podczas ladowania pliku metadanych obiektow: " + e.getMessage());
        }
    }

    public String getSpriteKeyForModel(String modelId) {
        return objectDefinitions.getOrDefault(modelId, "TILE_GRASS");
    }
}