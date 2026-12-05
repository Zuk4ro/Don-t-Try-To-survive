package engine.entities.components;

public class Transform extends Component {
    private float x, y;
    private float lastX, lastY;
    private float speed;

    public Transform(float x, float y, float speed) {
        this.x = x;
        this.y = y;
        this.lastX = x;
        this.lastY = y;
        this.speed = speed;
    }

    @Override
    public void update() {
        // Zapamiętanie pozycji z poprzedniej klatki w razie potrzeby cofnięcia przy kolizji
        lastX = x;
        lastY = y;
    }

    public void rollback() {
        this.x = lastX;
        this.y = lastY;
    }

    public void move(float dirX, float dirY, float deltaTime) {
        this.x += dirX * speed * deltaTime;
        this.y += dirY * speed * deltaTime;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public void setPosition(float x, float y) { this.x = x; this.y = y; }
    public float getSpeed() { return speed; }
    public void setSpeed(float speed) { this.speed = speed; }
}