package engine.ui;

import java.awt.Color;
import java.awt.Graphics;

public class HungerBar extends UIElement {
    private float hungerPercentage = 1.0f;

    public HungerBar(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    public void updateHunger(float hungerValue) {
        this.hungerPercentage = hungerValue / 100.0f;
        if (hungerPercentage < 0) hungerPercentage = 0;
    }

    @Override
    public void draw(Graphics g) {
        if (!visible) return;

        g.setColor(Color.BLACK);
        g.fillRect(x, y, width, height);

        g.setColor(Color.ORANGE);
        g.fillRect(x + 2, y + 2, (int) ((width - 4) * hungerPercentage), height - 4);

        g.setColor(Color.WHITE);
        g.drawString("GLOD", x + 5, y + 14);
    }
}