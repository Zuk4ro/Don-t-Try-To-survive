package engine.core;

import engine.entities.Player;
import engine.graphics.Renderer;
import engine.graphics.TextureCache;
import engine.input.InputHandler;
import engine.world.Chunk;
import engine.world.WorldManager;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;

public class GameEngine extends JPanel implements Runnable {
    private final int screenWidth = 1280;
    private final int screenHeight = 720;

    private Thread gameThread;
    private boolean isRunning = false;
    private final int FPS = 60;

    private InputHandler inputHandler;
    private WorldManager worldManager;
    private Player player;
    private Renderer renderer;

    private float cameraX = 0;
    private float cameraY = 0;

    private int lastChunkX = -9999;
    private int lastChunkY = -9999;

    private boolean isInventoryOpen = true; 
    private boolean iKeyReleased = true;

    public GameEngine() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        initGame();
    }

    private void initGame() {
        TextureCache.loadAll();

        inputHandler = new InputHandler();
        this.addKeyListener(inputHandler);

        worldManager = new WorldManager();
        player = new Player(8.0f, 8.0f); 
        renderer = new Renderer();

        worldManager.update(player);
    }

    public void startGame() {
        if (!isRunning) {
            isRunning = true;
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    public void stopGame() {
        isRunning = false;
        try {
            if (gameThread != null) {
                gameThread.join();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (isRunning) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                updateGame();
                repaint();
                delta--;
            }
        }
    }

    public void updateGame() {
        if (player != null) {
            boolean[] keys = inputHandler.getKeys();
            
            if (keys[KeyEvent.VK_I]) {
                if (iKeyReleased) {
                    isInventoryOpen = !isInventoryOpen;
                    iKeyReleased = false;
                }
            } else {
                iKeyReleased = true;
            }

            player.update(keys, worldManager);

            int currentChunkX = (int) Math.floor(player.getWorldX() / Chunk.SIZE);
            int currentChunkY = (int) Math.floor(player.getWorldY() / Chunk.SIZE);

            if (currentChunkX != lastChunkX || currentChunkY != lastChunkY) {
                worldManager.update(player);
                lastChunkX = currentChunkX;
                lastChunkY = currentChunkY;
            }

            int tileWidth = 64;
            int tileHeight = 32;
            cameraX = (player.getWorldX() - player.getWorldY()) * (tileWidth / 2.0f);
            cameraY = (player.getWorldX() + player.getWorldY()) * (tileHeight / 2.0f);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (renderer != null) {
            renderer.render(g2d, this, screenWidth, screenHeight, cameraX, cameraY);
        }

        g2d.dispose();
    }

    public boolean isRunning() { return isRunning; }
    public boolean isInventoryOpen() { return isInventoryOpen; }
    public InputHandler getInputHandler() { return inputHandler; }
    public WorldManager getWorldManager() { return worldManager; }
    public Player getPlayer() { return player; }
}