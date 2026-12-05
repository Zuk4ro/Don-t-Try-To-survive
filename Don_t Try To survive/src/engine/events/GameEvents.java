package engine.events;

public class GameEvents {

    // Wydarzenie zmiany punktow zdrowia (np. atak zombie, glod)
    public static class DamageEvent extends Event {
        private final String entityId;
        private final float amount;

        public DamageEvent(String entityId, float amount) {
            super("ENTITY_DAMAGE");
            this.entityId = entityId;
            this.amount = amount;
        }

        public String getEntityId() { return entityId; }
        public float getAmount() { return amount; }
    }

    // Wydarzenie zebrania przedmiotu ze swiata do ekwipunku
    public static class ItemPickupEvent extends Event {
        private final String entityId;
        private final String itemId;
        private final int count;

        public ItemPickupEvent(String entityId, String itemId, int count) {
            super("ITEM_PICKUP");
            this.entityId = entityId;
            this.itemId = itemId;
            this.count = count;
        }

        public String getEntityId() { return entityId; }
        public String getItemId() { return itemId; }
        public int getCount() { return count; }
    }
}