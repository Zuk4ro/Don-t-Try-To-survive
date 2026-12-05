package engine.items;

public class ItemStack {
    private final Item item;
    private int count;

    public ItemStack(Item item, int count) {
        this.item = item;
        this.count = count;
    }

    public Item getItem() { return item; }
    public int getCount() { return count; }

    public void add(int amount) {
        this.count += amount;
        if (this.count > item.getMaxStackSize()) {
            this.count = item.getMaxStackSize();
        }
    }

    public void remove(int amount) {
        this.count -= amount;
        if (this.count < 0) {
            this.count = 0;
        }
    }

    public boolean isFull() {
        return this.count >= item.getMaxStackSize();
    }
}