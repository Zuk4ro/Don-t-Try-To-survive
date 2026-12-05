package engine.events;

public class Packet {
    /**
     * Konwertuje dwuwymiarową tablicę kafelków Chunku na jeden ciąg tekstowy,
     * który łatwo przesłać przez standardowe gniazdo sieciowe (Socket).
     */
    public static String createChunkPacket(int chunkX, int chunkY, int[][] tiles) {
        StringBuilder sb = new StringBuilder();
        sb.append("CHUNK_DATA:").append(chunkX).append(",").append(chunkY).append(":");
        
        for (int x = 0; x < tiles.length; x++) {
            for (int y = 0; y < tiles[x].length; y++) {
                sb.append(tiles[x][y]);
                if (y < tiles[x].length - 1) sb.append(",");
            }
            if (x < tiles.length - 1) sb.append(";");
        }
        return sb.toString();
    }

    /**
     * Tworzy pakiet powitalny ze statystykami gracza.
     */
    public static String createPlayerInitPacket(int id, String name) {
        return "PLAYER_INIT:" + id + "," + name;
    }
}