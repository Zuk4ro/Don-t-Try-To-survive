package engine.events;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventManager {
    private final Map<String, List<EventListener>> listeners = new HashMap<>();

    /**
     * Rejestruje nowy system do nasluchiwania konkretnego typu wydarzenia.
     */
    public void subscribe(String eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    /**
     * Wyrejestrowuje sluchacza.
     */
    public void unsubscribe(String eventType, EventListener listener) {
        List<EventListener> list = listeners.get(eventType);
        if (list != null) {
            list.remove(listener);
        }
    }

    /**
     * Rozsyla wydarzenie do wszystkich zainteresowanych systemow.
     */
    public void triggerEvent(Event event) {
        List<EventListener> list = listeners.get(event.getEventType());
        if (list != null) {
            for (EventListener listener : new ArrayList<>(list)) {
                listener.onEvent(event);
            }
        }
    }
}