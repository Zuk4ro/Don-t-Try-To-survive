package engine.entities.components;

import engine.core.Time;

public class AIComponent extends Component {
    private Transform targetTransform;

    public AIComponent() {}

    public void setTarget(Transform targetTransform) {
        this.targetTransform = targetTransform;
    }

    @Override
    public void update() {
        if (targetTransform == null) return;

        Transform myTransform = owner.getComponent(Transform.class);
        if (myTransform == null) return;

        // Prosty algorytm śledzenia celu na osiach X i Y
        float dirX = targetTransform.getX() - myTransform.getX();
        float dirY = targetTransform.getY() - myTransform.getY();
        
        float length = (float) Math.sqrt(dirX * dirX + dirY * dirY);
        
        if (length > 1.0f) { // Jeśli jest dalej niż 1 jednostkę, idź w jego stronę
            dirX /= length;
            dirY /= length;
            myTransform.move(dirX, dirY, Time.getDeltaTime());
        }
    }
}