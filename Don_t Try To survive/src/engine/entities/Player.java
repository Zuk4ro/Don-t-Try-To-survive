package engine.entities;

import engine.graphics.TextureCache;
import engine.items.Inventory;
import engine.world.WorldManager;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.event.KeyEvent;

public class Player {
    private float worldX;
    private float worldY;
    private final float speed = 0.08f; 
    private final Inventory inventory;

    public Player(float startX, float startY) {
        this.worldX = startX;
        this.worldY = startY;
        this.inventory = new Inventory();
    }

    public void update(boolean[] keys, WorldManager worldManager) {
        float dx = 0;
        float dy = 0;

        if (keys[KeyEvent.VK_W] || keys[KeyEvent.VK_UP]) {
            dx -= 1.0f;
            dy -= 1.0f;
        }
        if (keys[KeyEvent.VK_S] || keys[KeyEvent.VK_DOWN]) {
            dx += 1.0f;
            dy += 1.0f;
        }
        if (keys[KeyEvent.VK_A] || keys[KeyEvent.VK_LEFT]) {
            dx -= 1.0f;
            dy += 1.0f;
        }
        if (keys[KeyEvent.VK_D] || keys[KeyEvent.VK_RIGHT]) {
            dx += 1.0f;
            dy -= 1.0f;
        }

        if (dx != 0 || dy != 0) {
            float length = (float) Math.sqrt(dx * dx + dy * dy);
            float finalDx = (dx / length) * speed;
            float finalDy = (dy / length) * speed;

            if (worldManager != null) {
                float targetX = worldX + finalDx;
                float targetY = worldY + finalDy;

                if (!worldManager.isTileBlocking(targetX, targetY)) {
                    worldX = targetX;
                    worldY = targetY;
                } else {
                    if (!worldManager.isTileBlocking(targetX, worldY)) {
                        worldX = targetX;
                    }
                    else if (!worldManager.isTileBlocking(worldX, targetY)) {
                        worldY = targetY;
                    }
                }
            } else {
                worldX += finalDx;
                worldY += finalDy;
            }
        }
    }

    public void render(Graphics2D g2d, int screenWidth, int screenHeight, float cameraX, float cameraY, int tileWidth, int tileHeight) {
        int offsetX = screenWidth / 2 - (int)cameraX;
        int offsetY = screenHeight / 2 - (int)cameraY;

        int isoX = (int) ((worldX - worldY) * (tileWidth / 2)) + offsetX;
        int isoY = (int) ((worldX + worldY) * (tileHeight / 2)) + offsetY;

        BufferedImage playerImg = TextureCache.get("PLAYER_DEFAULT");

        if (playerImg != null) {
            int playerWidth = 32;
            int playerHeight = 48;
            int drawX = isoX + (tileWidth / 2) - (playerWidth / 2);
            int drawY = isoY + (tileHeight / 2) - playerHeight;
            g2d.drawImage(playerImg, drawX, drawY, playerWidth, playerHeight, null);
        } else {
            g2d.setColor(Color.RED);
            int pWidth = 16;
            int pHeight = 32;
            int drawX = isoX + (tileWidth / 2) - (pWidth / 2);
            int drawY = isoY + (tileHeight / 2) - pHeight;
            g2d.fillOval(drawX, drawY, pWidth, pHeight);
        }
    }

    public float getWorldX() { return worldX; }
    public float getWorldY() { return worldY; }
    public Inventory getInventory() { return inventory; }
}