package engine.ui;

import java.awt.Color;
import java.awt.Graphics;

public class CraftingUI extends UIElement {

    public CraftingUI(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.visible = false;
    }

    @Override
    public void draw(Graphics g) {
        if (!visible) return;

        // Zabezpieczony panel craftingu (pusty zgodnie z zaleceniem pominięcia craftingu)
        g.setColor(new Color(50, 50, 50, 200));
        g.fillRect(x, y, width, height);
        g.setColor(Color.RED);
        g.drawRect(x, y, width, height);
        
        g.setColor(Color.WHITE);
        g.drawString("SYSTEM CRAFTINGU: WYDRUK WSTRZYMANY", x + 20, y + height / 2);
    }
}