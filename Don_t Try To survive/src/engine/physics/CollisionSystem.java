package engine.physics;

import engine.entities.Entity;
import java.util.List;

public class CollisionSystem {

    public void update(List<Entity> entities) {
        for (int i = 0; i < entities.size(); i++) {
            Entity e1 = entities.get(i);
            BoundingBox b1 = e1.getBoundingBox();
            if (b1 == null) continue;

            for (int j = i + 1; j < entities.size(); j++) {
                Entity e2 = entities.get(j);
                BoundingBox b2 = e2.getBoundingBox();
                if (b2 == null) continue;

                if (b1.intersects(b2)) {
                    resolveCollision(e1, e2);
                }
            }
        }
    }

    private void resolveCollision(Entity e1, Entity e2) {
        // Prosty system odpychania encji po wykryciu nakładania się hitboxów
        System.out.println("[CollisionSystem] Kolizja wykryta miedzy entity " + e1.getId() + " a " + e2.getId());
        
        // Jezeli e2 to obiekt statyczny (np. drzewo), cofamy pozycje gracza (e1)
        if (e2.isStatic()) {
            e1.rollbackPosition();
        } else {
            // Obie encje sa ruchome - rozsuwamy je delikatnie od siebie
            e1.rollbackPosition();
            e2.rollbackPosition();
        }
    }
}