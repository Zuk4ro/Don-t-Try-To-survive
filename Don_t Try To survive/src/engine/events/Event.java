package engine.events;

public abstract class Event {
    private final String eventType;
    private final long timestamp;

    public Event(String eventType) {
        this.eventType = eventType;
        this.timestamp = System.currentTimeMillis();
    }

    public String getEventType() {
        return eventType;
    }

    public long getTimestamp() {
        return timestamp;
    }
}