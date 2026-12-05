package engine.ui;

import java.awt.Graphics;

public abstract class UIElement {
    protected int x, y, width, height;
    protected boolean visible = true;

    public UIElement(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void draw(Graphics g);

    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }
}