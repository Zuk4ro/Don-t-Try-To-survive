package engine.items;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<Item> items = new ArrayList<>();
    private final int maxWeight = 300;
    private int currentWeight = 0;
    private final int maxSlots = 10; 

    public Inventory() {
        // Dodanie startowych przedmiotów z poprawną klasą Item
        addItem(new Item("shirt", "Clean Shirt", "ITEM_SHIRT", 1));
        addItem(new Item("pills", "Painkillers", "ITEM_PILLS", 1));
    }

    public boolean addItem(Item item) {
        if (item == null) return false;
        if (currentWeight + item.getWeight() <= maxWeight && items.size() < maxSlots) {
            items.add(item);
            recalculateWeight();
            return true;
        }
        return false;
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            recalculateWeight();
        }
    }

    private void recalculateWeight() {
        int sum = 0;
        for (Item item : items) {
            sum += item.getWeight();
        }
        this.currentWeight = sum;
    }

    public List<Item> getItems() { return items; }
    public int getCurrentWeight() { return currentWeight; }
    public int getMaxWeight() { return maxWeight; }
    public int getMaxSlots() { return maxSlots; }
}