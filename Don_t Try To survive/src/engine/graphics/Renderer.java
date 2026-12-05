package engine.graphics;

import engine.core.GameEngine;
import engine.entities.Player;
import engine.items.Inventory;
import engine.items.Item;
import engine.world.Chunk;
import engine.world.WorldManager;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.image.BufferedImage;
import java.util.Map;

public class Renderer {
    private final int tileWidth = 64;  
    private final int tileHeight = 32; 

    public void render(Graphics2D g2d, GameEngine engine, int screenWidth, int screenHeight, float cameraX, float cameraY) {
        if (engine == null) return;
        
        WorldManager worldManager = engine.getWorldManager();
        if (worldManager == null) return;

        Player player = engine.getPlayer();
        if (player == null) return;

        int offsetX = screenWidth / 2 - (int)cameraX;
        int offsetY = screenHeight / 2 - (int)cameraY;

        int playerChunkX = (int) Math.floor(player.getWorldX() / Chunk.SIZE);
        int playerChunkY = (int) Math.floor(player.getWorldY() / Chunk.SIZE);

        int renderDistance = 3;
        Map<Long, Chunk> chunks = worldManager.getLoadedChunks();

        // 1. RYSOWANIE PLANSZY GRY (Prawidłowe sortowanie izometryczne Y-sorting)
        for (int chunkYOffset = -renderDistance; chunkYOffset <= renderDistance; chunkYOffset++) {
            for (int chunkXOffset = -renderDistance; chunkXOffset <= renderDistance; chunkXOffset++) {
                int targetChunkX = playerChunkX + chunkXOffset;
                int targetChunkY = playerChunkY + chunkYOffset;

                long chunkKey = WorldManager.getChunkKey(targetChunkX, targetChunkY);
                Chunk chunk = chunks.get(chunkKey);

                if (chunk != null) {
                    renderIsometricChunkCombined(g2d, chunk, targetChunkX, targetChunkY, offsetX, offsetY, screenWidth, screenHeight);
                }
            }
        }
        
        player.render(g2d, screenWidth, screenHeight, cameraX, cameraY, tileWidth, tileHeight);

        // 2. RYSOWANIE INTERFEJSU (UI) NA EKRANIE GRY (MISSING ASSET MOCKUP)
        if (engine.isInventoryOpen()) {
            renderInventoryUI(g2d, player.getInventory(), screenHeight);
        }
    }

    private void renderInventoryUI(Graphics2D g2d, Inventory inventory, int screenHeight) {
        int panelWidth = 120;
        int panelHeight = screenHeight - 40;
        int startX = 10;
        int startY = 20;

        BufferedImage panelBg = TextureCache.get("INVENTORY_PANEL");
        if (panelBg != null) {
            g2d.drawImage(panelBg, startX, startY, panelWidth, panelHeight, null);
        } else {
            // Czysty, wściekły róż jako brakujący zasób panelu
            g2d.setColor(new Color(255, 0, 255)); 
            g2d.fillRect(startX, startY, panelWidth, panelHeight);
        }

        // Napis wagi
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.setColor(Color.WHITE);
        g2d.drawString("Weight", startX + 15, startY + 25);

        // Zielone liczby wagi
        g2d.setColor(new Color(50, 205, 50));
        g2d.drawString(inventory.getCurrentWeight() + "/" + inventory.getMaxWeight(), startX + 15, startY + 45);

        int slotSize = 48;
        int slotStartX = startX + 15;
        int slotStartY = startY + 65;
        int padding = 4;

        for (int i = 0; i < inventory.getMaxSlots(); i++) {
            int currentSlotY = slotStartY + i * (slotSize + padding);

            if (i < inventory.getItems().size()) {
                Item item = inventory.getItems().get(i);
                BufferedImage itemImg = TextureCache.get(item.getSpriteKey());
                if (itemImg != null) {
                    g2d.drawImage(itemImg, slotStartX + 4, currentSlotY + 4, slotSize - 8, slotSize - 8, null);
                } else {
                    // Czysty różowy kwadrat dla przedmiotu bez tekstury
                    g2d.setColor(new Color(255, 0, 255));
                    g2d.fillRect(slotStartX, currentSlotY, slotSize, slotSize);
                }
            }
        }

        // Dolny przycisk rzemiosła
        int craftButtonY = panelHeight - 20;
        
        BufferedImage craftIcon = TextureCache.get("UI_CRAFT_ICON");
        if (craftIcon != null) {
            g2d.drawImage(craftIcon, slotStartX + 6, craftButtonY + 6, slotSize - 12, slotSize - 12, null);
        } else {
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.PLAIN, 10));
            g2d.drawString("Craft", slotStartX + 12, craftButtonY + 28);
        }
    }

    private void renderIsometricChunkCombined(Graphics2D g2d, Chunk chunk, int chunkX, int chunkY, int offsetX, int offsetY, int sw, int sh) {
        int chunkStartX = chunkX * Chunk.SIZE;
        int chunkStartY = chunkY * Chunk.SIZE;

        // Prawidłowe renderowanie kafelków wewnątrz chunku zapobiegające schodkowaniu mapy
        for (int y = 0; y < Chunk.SIZE; y++) {
            for (int x = 0; x < Chunk.SIZE; x++) {
                int globalX = chunkStartX + x;
                int globalY = chunkStartY + y;

                // Transformacja współrzędnych świata na rzut izometryczny 2.5D
                int isoX = (globalX - globalY) * (tileWidth / 2) + offsetX;
                int isoY = (globalX + globalY) * (tileHeight / 2) + offsetY;

                if (isoX > -tileWidth && isoX < sw && isoY > -tileHeight && isoY < sh) {
                    String biome = chunk.getTile(x, y);
                    String spriteKey = mapBiomeToSpriteKey(biome);
                    BufferedImage tileImg = TextureCache.get(spriteKey);

                    if (tileImg != null) {
                        g2d.drawImage(tileImg, isoX, isoY, tileWidth, tileHeight, null);
                    } else {
                        g2d.setColor(getBiomeColorFallback(biome));
                        Polygon diamond = new Polygon();
                        diamond.addPoint(isoX + tileWidth / 2, isoY);
                        diamond.addPoint(isoX + tileWidth,     isoY + tileHeight / 2);
                        diamond.addPoint(isoX + tileWidth / 2, isoY + tileHeight);
                        diamond.addPoint(isoX,                 isoY + tileHeight / 2);
                        g2d.fillPolygon(diamond);
                    }

                    String objType = chunk.getObject(x, y);
                    boolean isWater = "TILE_WATER".equals(biome);
                    boolean hasSolidObject = (objType != null && (objType.equals("OBJ_TREE") || objType.equals("OBJ_ROCK")));

                    if (isWater || hasSolidObject) {
                        g2d.setStroke(new BasicStroke(2.0f));
                        
                        if (isWater) {
                            g2d.setColor(new Color(255, 0, 0, 120));
                            Polygon hitDiamond = new Polygon();
                            hitDiamond.addPoint(isoX + tileWidth / 2, isoY);
                            hitDiamond.addPoint(isoX + tileWidth,     isoY + tileHeight / 2);
                            hitDiamond.addPoint(isoX + tileWidth / 2, isoY + tileHeight);
                            hitDiamond.addPoint(isoX,                 isoY + tileHeight / 2);
                            g2d.drawPolygon(hitDiamond);
                        } else {
                            g2d.setColor(new Color(255, 69, 0, 220)); 
                            int sizeW = (int)(tileWidth * 0.9f);
                            int sizeH = (int)(tileHeight * 0.9f);
                            int cenX = isoX + (tileWidth / 2);
                            int cenY = isoY + (tileHeight / 2);

                            Polygon objHitbox = new Polygon();
                            objHitbox.addPoint(cenX,         cenY - sizeH / 2);
                            objHitbox.addPoint(cenX + sizeW / 2, cenY);
                            objHitbox.addPoint(cenX,         cenY + sizeH / 2);
                            objHitbox.addPoint(cenX - sizeW / 2, cenY);
                            g2d.drawPolygon(objHitbox);
                        }
                    }

                    if (hasSolidObject) {
                        BufferedImage objImg = TextureCache.get(objType);

                        int objWidth = 32;
                        int objHeight = 32; 
                        if (objType.equals("OBJ_TREE")) {
                            objWidth = 32;
                            objHeight = 64; 
                        }

                        int drawX = isoX + (tileWidth / 2) - (objWidth / 2);
                        int drawY = isoY + (tileHeight / 2) - (objHeight * 3 / 4); 

                        if (objImg != null) {
                            g2d.drawImage(objImg, drawX, drawY, objWidth, objHeight, null);
                        } else {
                            if (objType.equals("OBJ_TREE")) {
                                g2d.setColor(new Color(34, 139, 34));
                                g2d.fillRect(drawX, drawY, 16, 32);
                            } else {
                                g2d.setColor(Color.GRAY);
                                g2d.fillRect(drawX, drawY, 16, 16);
                            }
                        }
                    }
                }
            }
        }
    }

    private String mapBiomeToSpriteKey(String biome) {
        if (biome == null) return "TILE_GRASS";
        switch (biome) {
            case "TILE_WATER": return "TILE_WATER";
            case "TILE_SAND":  return "TILE_SAND";
            case "TILE_GRASS": return "TILE_GRASS";
            case "TILE_SWAMP": return "TILE_SWAMP";
            case "TILE_SNOW":  return "TILE_SNOW";
            default:           return "TILE_GRASS";
        }
    }

    private Color getBiomeColorFallback(String biome) {
        if (biome == null) return new Color(34, 139, 34);
        switch (biome) {
            case "TILE_WATER": return new Color(30, 144, 255);  
            case "TILE_SAND":  return new Color(244, 164, 96);   
            case "TILE_GRASS": return new Color(34, 139, 34);   
            case "TILE_SWAMP": return new Color(85, 107, 47);   
            case "TILE_SNOW":  return new Color(240, 248, 255);  
            default:           return Color.MAGENTA;            
        }
    }
}