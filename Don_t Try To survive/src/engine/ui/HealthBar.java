package engine.ui;

import java.awt.Color;
import java.awt.Graphics;

public class HealthBar extends UIElement {
    private float healthPercentage = 1.0f;

    public HealthBar(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    public void updateHealth(float current, float max) {
        this.healthPercentage = current / max;
        if (healthPercentage < 0) healthPercentage = 0;
    }

    @Override
    public void draw(Graphics g) {
        if (!visible) return;

        // Tlo paska (Czarne)
        g.setColor(Color.BLACK);
        g.fillRect(x, y, width, height);

        // Wypelnienie (Czerwone)
        g.setColor(Color.RED);
        g.fillRect(x + 2, y + 2, (int) ((width - 4) * healthPercentage), height - 4);

        // Napis
        g.setColor(Color.WHITE);
        g.drawString("ZDROWIE", x + 5, y + 14);
    }
}