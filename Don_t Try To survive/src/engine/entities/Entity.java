package engine.entities;

import engine.entities.components.Component;
import engine.entities.components.Transform;
import engine.physics.BoundingBox;
import java.util.HashMap;
import java.util.Map;

public class Entity {
    private final String id;
    private final boolean isStatic;
    private final Map<Class<? extends Component>, Component> components = new HashMap<>();
    private BoundingBox boundingBox;

    public Entity(String id, boolean isStatic) {
        this.id = id;
        this.isStatic = isStatic;
    }

    public void addComponent(Component component) {
        component.setOwner(this);
        components.put(component.getClass(), component);
    }

    @SuppressWarnings("unchecked")
    public <T extends Component> T getComponent(Class<T> componentClass) {
        return (T) components.get(componentClass);
    }

    public void update() {
        for (Component component : components.values()) {
            component.update();
        }
        
        // Aktualizacja pozycji hitboxa na podstawie komponentu Transform
        Transform transform = getComponent(Transform.class);
        if (transform != null && boundingBox != null) {
            boundingBox.setPosition(transform.getX(), transform.getY());
        }
    }

    public void rollbackPosition() {
        Transform transform = getComponent(Transform.class);
        if (transform != null) {
            transform.rollback();
        }
    }

    public String getId() { return id; }
    public boolean isStatic() { return isStatic; }
    public BoundingBox getBoundingBox() { return boundingBox; }
    public void setBoundingBox(BoundingBox box) { this.boundingBox = box; }
}