package engine.world;

public class WorldGenerator {
    private final double[] noiseTable = new double[256];

    public WorldGenerator(long seed) {
        // Generowanie gładkiej tabeli losowej na podstawie seeda
        java.util.Random rand = new java.util.Random(seed);
        for (int i = 0; i < 256; i++) {
            noiseTable[i] = rand.nextDouble();
        }
    }

    /**
     * Główna funkcja mapująca gładki szum na biomy świata.
     */
    public String getBiomeAt(int globalX, int globalY, int worldWidth, int worldHeight) {
        // ZWIĘKSZONA SKALA: Zmieniamy z 0.003 na 0.15, żeby biomy zmieniały się gęsto,
        // i były widoczne na małym obszarze startowym bez konieczności chodzenia kamerą.
        double scale1 = 0.15;  
        double scale2 = 0.4;   

        // Łączenie dwóch warstw szumu
        double noiseValue = (smoothNoise(globalX * scale1, globalY * scale1) * 0.7) +
                            (smoothNoise(globalX * scale2, globalY * scale2) * 0.3);

        // Mapowanie wartości [0.0, 1.0] na konkretne biomy
        if (noiseValue < 0.35) {
            return "TILE_WATER";   // Ocean
        } else if (noiseValue < 0.42) {
            return "TILE_SAND";    // Plaża
        } else if (noiseValue < 0.65) {
            return "TILE_GRASS";   // Trawa / Las
        } else if (noiseValue < 0.80) {
            return "TILE_SWAMP";   // Bagno
        } else {
            return "TILE_SNOW";    // Śnieg / Góry
        }
    }

    /**
     * Super płynny, matematyczny szum dwuwymiarowy oparty na interpolacji cosinusowej.
     */
    private double smoothNoise(double x, double y) {
        int x0 = (int) Math.floor(x);
        int y0 = (int) Math.floor(y);

        double fracX = x - x0;
        double fracY = y - y0;

        // Gładkie przejście cosinusowe zamiast liniowego
        double fX = (1.0 - Math.cos(fracX * Math.PI)) * 0.5;
        double fY = (1.0 - Math.cos(fracY * Math.PI)) * 0.5;

        // Pobranie wartości dla 4 sąsiadujących punktów siatki
        double v1 = getNoiseVal(x0, y0);
        double v2 = getNoiseVal(x0 + 1, y0);
        double v3 = getNoiseVal(x0, y0 + 1);
        double v4 = getNoiseVal(x0 + 1, y0 + 1);

        // Interpolacja dwuliniowa
        double i1 = v1 + fX * (v2 - v1);
        double i2 = v3 + fX * (v4 - v3);

        return i1 + fY * (i2 - i1);
    }

    private double getNoiseVal(int x, int y) {
        int hash = Math.abs((x * 1619 + y * 31337) % 256);
        return noiseTable[hash];
    }
}