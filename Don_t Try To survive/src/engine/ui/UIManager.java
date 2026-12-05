package engine.ui;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class UIManager {
    private final List<UIElement> elements = new ArrayList<>();

    public void addElement(UIElement element) {
        elements.add(element);
    }

    public void drawAll(Graphics g) {
        for (UIElement element : elements) {
            element.draw(g);
        }
    }
}