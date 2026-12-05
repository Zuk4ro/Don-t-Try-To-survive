package engine.core;

import engine.entities.Player;
import engine.events.Packet;
import engine.world.TerrainGenerator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final Player player;
    private PrintWriter out;
    private BufferedReader in;
    private boolean isConnected = true;

    private final int CHUNK_SIZE = 16;
    private final ConcurrentHashMap<String, int[][]> loadedChunks = new ConcurrentHashMap<>();

    private int health = 100;
    private int hunger = 100;
    private long lastSurvivalTick = System.currentTimeMillis();

    private float zombieX = 14;
    private float zombieY = 14;
    private long lastZombieMove = System.currentTimeMillis();

    public ClientHandler(Socket socket, Player player) {
        this.socket = socket;
        this.player = player;
    }

    @Override
    public void run() {
        try {
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println(Packet.createPlayerInitPacket(player.getId(), player.getName()));

            player.getTransform().x = 8;
            player.getTransform().y = 8;
            
            checkAndLoadSurroundingChunks();
            sendGameState();

            new Thread(this::survivalAndAiLoop).start();

            String clientMessage;
            while (isConnected && (clientMessage = in.readLine()) != null) {
                if (clientMessage.startsWith("MOVE:")) {
                    String[] parts = clientMessage.substring(5).split(",");
                    float dx = Float.parseFloat(parts[0]);
                    float dy = Float.parseFloat(parts[1]);
                    
                    float targetX = player.getTransform().x + dx;
                    float targetY = player.getTransform().y + dy;
                    
                    int chunkX = (int) Math.floor(targetX / CHUNK_SIZE);
                    int chunkY = (int) Math.floor(targetY / CHUNK_SIZE);
                    int localX = (int) (targetX - (chunkX * CHUNK_SIZE));
                    int localY = (int) (targetY - (chunkY * CHUNK_SIZE));
                    if (localX < 0) localX += CHUNK_SIZE;
                    if (localY < 0) localY += CHUNK_SIZE;

                    String chunkKey = chunkX + "," + chunkY;
                    if (!loadedChunks.containsKey(chunkKey)) {
                        loadedChunks.put(chunkKey, TerrainGenerator.generateChunkData(chunkX, chunkY, CHUNK_SIZE));
                    }
                    
                    int tileType = loadedChunks.get(chunkKey)[localX][localY];

                    // SYSTEM KOLIZJI: Blokada wchodzenia do wody (2)
                    if (tileType == 0 || tileType == 1) {
                        player.move(dx, dy);
                        checkAndLoadSurroundingChunks();
                    }
                    sendGameState();
                }
            }

        } catch (IOException e) {
            System.out.println("[SIEĆ] Rozłączono: " + player.getName());
        } finally {
            closeConnection();
        }
    }

    private void survivalAndAiLoop() {
        while (isConnected) {
            long now = System.currentTimeMillis();

            if (now - lastSurvivalTick >= 3000) {
                if (hunger > 0) hunger -= 2;
                else health = Math.max(0, health - 5);
                lastSurvivalTick = now;
                sendGameState();
            }

            if (now - lastZombieMove >= 1000) {
                float pX = player.getTransform().x;
                float pY = player.getTransform().y;

                zombieX += Math.signum(pX - zombieX);
                zombieY += Math.signum(pY - zombieY);

                if ((int)zombieX == (int)pX && (int)zombieY == (int)pY) {
                    health = Math.max(0, health - 15);
                }
                lastZombieMove = now;
                sendGameState();
            }

            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }
    }

    private void sendGameState() {
        if (out == null) return;
        out.println("GAME_STATE:" + player.getTransform().x + "," + player.getTransform().y + ":" + zombieX + "," + zombieY + ":" + health + "," + hunger);
    }

    private void checkAndLoadSurroundingChunks() {
        int currentChunkX = (int) Math.floor(player.getTransform().x / CHUNK_SIZE);
        int currentChunkY = (int) Math.floor(player.getTransform().y / CHUNK_SIZE);

        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                int targetCX = currentChunkX + x;
                int targetCY = currentChunkY + y;
                String key = targetCX + "," + targetCY;

                if (!loadedChunks.containsKey(key)) {
                    int[][] chunkTiles = TerrainGenerator.generateChunkData(targetCX, targetCY, CHUNK_SIZE);
                    loadedChunks.put(key, chunkTiles);
                    out.println(Packet.createChunkPacket(targetCX, targetCY, chunkTiles));
                }
            }
        }
    }

    private void closeConnection() {
        isConnected = false;
        try {
            if (out != null) out.close();
            if (in != null) in.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}