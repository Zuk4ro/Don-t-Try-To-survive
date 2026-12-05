package engine.world;

import engine.entities.Player;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class WorldManager {
    private final Map<Long, Chunk> loadedChunks = new ConcurrentHashMap<>();
    private final long worldSeed;

    public WorldManager() {
        this.worldSeed = System.currentTimeMillis();
    }

    public static long getChunkKey(int x, int y) {
        return ((long) x << 32) | (y & 0xFFFFFFFFL);
    }

    /**
     * Sprawdzanie kolizji. Zwiększono promień hitboxa dwukrotnie, przez co gracz
     * zatrzyma się dalej od środka pnia drzewa lub skały.
     */
    public boolean isTileBlocking(float worldX, float worldY) {
        int globalTileX = (int) Math.floor(worldX);
        int globalTileY = (int) Math.floor(worldY);

        int chunkX = (int) Math.floor((double) globalTileX / Chunk.SIZE);
        int chunkY = (int) Math.floor((double) globalTileY / Chunk.SIZE);
        
        long chunkKey = getChunkKey(chunkX, chunkY);
        Chunk chunk = loadedChunks.get(chunkKey);
        
        if (chunk == null) {
            return true; 
        }

        int localX = globalTileX - (chunkX * Chunk.SIZE);
        int localY = globalTileY - (chunkY * Chunk.SIZE);

        if (localX < 0 || localX >= Chunk.SIZE || localY < 0 || localY >= Chunk.SIZE) {
            return true;
        }

        String tileType = chunk.getTile(localX, localY);
        if (tileType != null && tileType.equals("TILE_WATER")) {
            return true;
        }

        String objectType = chunk.getObject(localX, localY);
        if (objectType != null && !objectType.isEmpty()) {
            if (objectType.equals("OBJ_TREE") || objectType.equals("OBJ_ROCK")) {
                float tileCenterX = globalTileX + 0.5f;
                float tileCenterY = globalTileY + 0.5f;

                float distX = worldX - tileCenterX;
                float distY = worldY - tileCenterY;
                float distanceSq = distX * distX + distY * distY;

                // POPRAWKA: Zwiększono próg odległości z 0.09f do 0.36f (hitbox większy 2x)
                if (distanceSq < 0.36f) {
                    return true;
                }
            }
        }

        return false;
    }

    public void update(Player player) {
        if (player == null) return;

        int playerChunkX = (int) Math.floor(player.getWorldX() / Chunk.SIZE);
        int playerChunkY = (int) Math.floor(player.getWorldY() / Chunk.SIZE);

        int renderDistance = 3;

        for (int x = -renderDistance; x <= renderDistance; x++) {
            for (int y = -renderDistance; y <= renderDistance; y++) {
                int targetX = playerChunkX + x;
                int targetY = playerChunkY + y;
                long chunkKey = getChunkKey(targetX, targetY);

                if (!loadedChunks.containsKey(chunkKey)) {
                    Chunk newChunk = generateChunk(targetX, targetY);
                    loadedChunks.put(chunkKey, newChunk);
                }
            }
        }
    }

    private Chunk generateChunk(int chunkX, int chunkY) {
        Chunk chunk = new Chunk(chunkX, chunkY);
        int chunkStartX = chunkX * Chunk.SIZE;
        int chunkStartY = chunkY * Chunk.SIZE;

        float biomeScale = 150.0f; 

        for (int x = 0; x < Chunk.SIZE; x++) {
            for (int y = 0; y < Chunk.SIZE; y++) {
                int globalX = chunkStartX + x;
                int globalY = chunkStartY + y;

                float temperature = getPerlinNoise(globalX / biomeScale, globalY / biomeScale, worldSeed);
                float moisture = getPerlinNoise(globalX / biomeScale, globalY / biomeScale, worldSeed + 99999);

                String tileBiome = determineBiome(temperature, moisture);
                chunk.setTile(x, y, tileBiome);

                if (!tileBiome.equals("TILE_WATER")) {
                    float densityNoise = pseudoRandomNoise(globalX, globalY, worldSeed + 55555);
                    
                    if (densityNoise > 0.96f) {
                        if (tileBiome.equals("TILE_GRASS") || tileBiome.equals("TILE_SWAMP")) {
                            chunk.setObject(x, y, "OBJ_TREE");
                        } else if (tileBiome.equals("TILE_SAND") || tileBiome.equals("TILE_SNOW")) {
                            chunk.setObject(x, y, "OBJ_ROCK");
                        } else {
                            chunk.setObject(x, y, densityNoise > 0.98f ? "OBJ_ROCK" : "OBJ_TREE");
                        }
                    }
                }
            }
        }

        return chunk;
    }

    private String determineBiome(float temperature, float moisture) {
        if (temperature < -0.3f) return "TILE_SNOW";
        if (temperature > 0.2f && moisture < -0.3f) return "TILE_SAND";
        if (moisture > 0.4f) {
            return (temperature < 0.0f) ? "TILE_WATER" : "TILE_SWAMP";
        }
        if (moisture > 0.2f && temperature < 0.1f) return "TILE_WATER";
        return "TILE_GRASS";
    }

    private float getPerlinNoise(float x, float y, long seed) {
        int x0 = (int) Math.floor(x);
        int x1 = x0 + 1;
        int y0 = (int) Math.floor(y);
        int y1 = y0 + 1;

        float sx = x - (float) x0;
        float sy = y - (float) y0;

        float fX = sx * sx * (3.0f - 2.0f * sx);
        float fY = sy * sy * (3.0f - 2.0f * sy);

        float n0 = pseudoRandomNoise(x0, y0, seed);
        float n1 = pseudoRandomNoise(x1, y0, seed);
        float ix0 = n0 + fX * (n1 - n0);

        n0 = pseudoRandomNoise(x0, y1, seed);
        n1 = pseudoRandomNoise(x1, y1, seed);
        float ix1 = n0 + fX * (n1 - n0);

        return (ix0 + fY * (ix1 - ix0)) * 2.0f - 1.0f;
    }

    private float pseudoRandomNoise(int x, int y, long seed) {
        long n = x * 49632L + y * 32517L + seed;
        n = (n << 13) ^ n;
        long co = (n * (n * n * 15731L + 789221L) + 1376312589L) & 0x7fffffffL;
        return (float) co / 2147483647.0f;
    }

    public Map<Long, Chunk> getLoadedChunks() {
        return loadedChunks;
    }
}