package engine.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class EntityManager {
    // Bezpieczna lista dla watkow sieciowych serwera dedykowanego
    private final List<Entity> entities = new CopyOnWriteArrayList<>();

    public void spawnEntity(Entity entity) {
        entities.add(entity);
        System.out.println("[EntityManager] Spawnowano nowa encje: " + entity.getId());
    }

    public void removeEntity(Entity entity) {
        entities.remove(entity);
        System.out.println("[EntityManager] Usunieto encje: " + entity.getId());
    }

    public void update() {
        for (Entity entity : entities) {
            entity.update();
        }
    }

    public List<Entity> getEntities() {
        return new ArrayList<>(entities);
    }
}