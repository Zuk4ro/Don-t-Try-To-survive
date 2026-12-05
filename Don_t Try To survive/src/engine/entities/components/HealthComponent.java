package engine.entities.components;

public class HealthComponent extends Component {
    private float maxHealth;
    private float currentHealth;

    public HealthComponent(float maxHealth) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
    }

    @Override
    public void update() {
        if (currentHealth <= 0) {
            currentHealth = 0;
            // Logika śmierci obiektu obsłużona przez EntityManager
        }
    }

    public void damage(float amount) {
        this.currentHealth -= amount;
        System.out.println("[HealthComponent] Entity " + owner.getId() + " otrzymało obrażenia: " + amount + ". HP: " + currentHealth);
    }

    public void heal(float amount) {
        this.currentHealth += amount;
        if (this.currentHealth > maxHealth) {
            this.currentHealth = maxHealth;
        }
    }

    public float getCurrentHealth() { return currentHealth; }
    public float getMaxHealth() { return maxHealth; }
}