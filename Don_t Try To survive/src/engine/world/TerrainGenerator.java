package engine.world;

import java.util.Random;

public class TerrainGenerator {
    private final Random random;

    public TerrainGenerator(long seed) {
        this.random = new Random(seed);
    }

    /**
     * Decyduje, czy na danym kaflu biomu powinno zespawnowac sie drzewo lub zasob.
     * Zwraca ID obiektu ("TREE", "ROCK", lub "NONE").
     */
    public String determineLocalStructure(String biome, int x, int y) {
        // Losowosc oparta na pozycji kafla, aby obiekty staly stale w tych samych miejscach
        long tileSeed = (long) x * 34123 + (long) y * 92817;
        random.setSeed(tileSeed);
        double chance = random.nextDouble();

        if (biome.equals("FOREST")) {
            if (chance < 0.25) return "TREE";
            if (chance < 0.28) return "BUSH";
        } else if (biome.equals("CONTINENT_LAND") || biome.equals("PLAINS")) {
            if (chance < 0.05) return "TREE";
            if (chance < 0.07) return "ROCK";
        } else if (biome.equals("SWAMP_ISLAND")) {
            if (chance < 0.15) return "TREE";
        }
        
        return "NONE";
    }
}