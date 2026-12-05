package engine.ui;

import engine.items.Inventory;
import engine.items.ItemStack;
import java.awt.Color;
import java.awt.Graphics;

public class InventoryUI extends UIElement {
    private Inventory inventory;

    public InventoryUI(int x, int y, Inventory inventory) {
        super(x, y, 200, 300);
        this.inventory = inventory;
        this.visible = false; // Domyslnie schowany, otwierany klawiszem 'I'
    }

    @Override
    public void draw(Graphics g) {
        if (!visible || inventory == null) return;

        // Ramka glowna ekwipunku
        g.setColor(new Color(0, 0, 0, 180)); // Polprzezroczyste czarne tlo
        g.fillRect(x, y, width, height);
        g.setColor(Color.GRAY);
        g.drawRect(x, y, width, height);

        g.setColor(Color.WHITE);
        g.drawString("EKVIPUNEK", x + 10, y + 20);

        // Rysowanie slotow (siatka 4x6)
        ItemStack[] slots = inventory.getSlots();
        int slotSize = 40;
        int padding = 5;

        for (int i = 0; i < slots.length; i++) {
            int row = i / 4;
            int col = i % 4;

            int slotX = x + 10 + (col * (slotSize + padding));
            int slotY = y + 30 + (row * (slotSize + padding));

            g.setColor(Color.DARK_GRAY);
            g.fillRect(slotX, slotY, slotSize, slotSize);
            g.setColor(Color.LIGHT_GRAY);
            g.drawRect(slotX, slotY, slotSize, slotSize);

            // Jesli slot zawiera przedmiot, wyswietl jego nazwe/ilosc
            if (slots[i] != null) {
                g.setColor(Color.GREEN);
                g.drawString(slots[i].getItem().getName().substring(0, Math.min(slots[i].getItem().getName().length(), 5)), slotX + 2, slotY + 20);
                g.setColor(Color.WHITE);
                g.drawString(String.valueOf(slots[i].getCount()), slotX + 25, slotY + 35);
            }
        }
    }
}