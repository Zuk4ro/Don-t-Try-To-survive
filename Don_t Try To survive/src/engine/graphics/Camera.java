package engine.graphics;

public class Camera {
    private float x;
    private float y;

    public Camera(float startX, float startY) {
        this.x = startX;
        this.y = startY;
    }

    /**
     * Płynnie centruje kamere na pozycji gracza w rzucie izometrycznym.
     */
    public void centerOn(float targetWorldX, float targetWorldY, int screenWidth, int screenHeight) {
        // Konwersja pozycji swiata gracza na pozycje izometryczna ekranu
        int targetIsoX = (int) ((targetWorldX - targetWorldY) * 32);
        int targetIsoY = (int) ((targetWorldX + targetWorldY) * 16);

        // Prosta interpolacja liniowa (Lerp) dla plynnosci ruchu kamery (jak w PZ)
        this.x += (targetIsoX - this.x) * 0.05f;
        this.y += (targetIsoY - this.y) * 0.05f;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public void setPosition(float x, float y) { this.x = x; this.y = y; }
}