package engine.world;

public class Chunk {
    public static final int SIZE = 16;
    private final int chunkX;
    private final int chunkY;
    
    private final String[][] tiles = new String[SIZE][SIZE];
    private final String[][] objects = new String[SIZE][SIZE]; // Nowa warstwa na drzewa i skały

    public Chunk(int chunkX, int chunkY) {
        this.chunkX = chunkX;
        this.chunkY = chunkY;
    }

    public void setTile(int x, int y, String biomeType) {
        if (x >= 0 && x < SIZE && y >= 0 && y < SIZE) {
            tiles[x][y] = biomeType;
        }
    }

    public String getTile(int x, int y) {
        if (x >= 0 && x < SIZE && y >= 0 && y < SIZE) {
            return tiles[x][y];
        }
        return "TILE_GRASS";
    }

    public void setObject(int x, int y, String objectType) {
        if (x >= 0 && x < SIZE && y >= 0 && y < SIZE) {
            objects[x][y] = objectType;
        }
    }

    public String getObject(int x, int y) {
        if (x >= 0 && x < SIZE && y >= 0 && y < SIZE) {
            return objects[x][y];
        }
        return null;
    }

    public int getChunkX() {
        return chunkX;
    }

    public int getChunkY() {
        return chunkY;
    }
}