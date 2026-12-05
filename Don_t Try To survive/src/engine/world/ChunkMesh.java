package engine.world;

import java.awt.image.BufferedImage;

public class ChunkMesh {
    private final Chunk chunk;
    private BufferedImage cachedImage;
    private boolean isDirty;

    public ChunkMesh(Chunk chunk) {
        this.chunk = chunk;
        this.isDirty = true;
    }

    /**
     * Flaga informujaca, czy podloze chunku zmienilo sie i wymaga ponownego wyrysowania do bufora.
     */
    public boolean isDirty() {
        return isDirty;
    }

    public void setDirty(boolean dirty) {
        this.isDirty = dirty;
    }

    public Chunk getChunk() {
        return chunk;
    }

    public BufferedImage getCachedImage() {
        return cachedImage;
    }

    public void setCachedImage(BufferedImage cachedImage) {
        this.cachedImage = cachedImage;
        this.isDirty = false;
    }
}