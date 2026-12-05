package engine.graphics;

import engine.entities.Entity;
import engine.entities.components.Transform;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DepthSorter {

    /**
     * Sortuje liste encji wedlug ich pozycji na osi Y (od gory ekranu do dolu).
     */
    public void sortEntitiesByDepth(List<Entity> entities) {
        List<Entity> sortableList = new ArrayList<>(entities);

        Collections.sort(sortableList, new Comparator<Entity>() {
            @Override
            public int compare(Entity e1, Entity e2) {
                Transform t1 = e1.getComponent(Transform.class);
                Transform t2 = e2.getComponent(Transform.class);

                if (t1 == null || t2 == null) return 0;

                // Suma X + Y okresla glebokosc w rzucie izometrycznym 2.5D
                float depth1 = t1.getX() + t1.getY();
                float depth2 = t2.getX() + t2.getY();

                return Float.compare(depth1, depth2);
            }
        });

        // Czyszczenie i podmiana zawartosci listy (opcjonalnie do wykorzystania w petli renderu)
        entities.clear();
        entities.addAll(sortableList);
    }
}