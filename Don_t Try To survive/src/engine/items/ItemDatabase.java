package engine.items;

import java.util.HashMap;
import java.util.Map;

public class ItemDatabase {
    private static final Map<String, Item> items = new HashMap<>();

    static {
        // Rejestracja podstawowych przedmiotow survivalowych
        registerItem(new Item("axe", "Siekiera", "WEAPON", false, 1));
        registerItem(new Item("wood", "Drewno", "RESOURCE", true, 50));
        registerItem(new Item("stone", "Kamien", "RESOURCE", true, 50));
        registerItem(new Item("canned_beans", "Konserwa fasoli", "FOOD", true, 10));
        registerItem(new Item("medkit", "Apteczka", "MEDICAL", true, 5));
    }

    private static void registerItem(Item item) {
        items.put(item.getId(), item);
    }

    /**
     * Pobiera wzorzec przedmiotu z bazy danych po jego unikalnym ID.
     */
    public static Item getItem(String id) {
        return items.get(id);
    }
}