package engine.entities.components;

import engine.core.Time;

public class HungerComponent extends Component {
    private float hunger = 100.0f;
    private final float burnRate = 0.05f; // Jak szybko głoduje z każdą sekundą

    @Override
    public void update() {
        if (hunger > 0) {
            hunger -= burnRate * Time.getDeltaTime();
        } else {
            hunger = 0;
            // Głód zadaje obrażenia zdrowiu, jeśli encja posiada HealthComponent
            HealthComponent hp = owner.getComponent(HealthComponent.class);
            if (hp != null) {
                hp.damage(1.0f * Time.getDeltaTime());
            }
        }
    }

    public void eat(float amount) {
        this.hunger += amount;
        if (this.hunger > 100.0f) {
            this.hunger = 100.0f;
        }
    }

    public float getHunger() { return hunger; }
}