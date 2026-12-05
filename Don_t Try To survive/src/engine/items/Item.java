package engine.items;

public class Item {
    private final String id;
    private final String name;
    private final String spriteKey;
    private final int weight;

    public Item(String id, String name, String spriteKey, int weight) {
        this.id = id;
        this.name = name;
        this.spriteKey = spriteKey;
        this.weight = weight;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSpriteKey() { return spriteKey; }
    public int getWeight() { return weight; }
}