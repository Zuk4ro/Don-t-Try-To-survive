package engine.game;

import java.io.Serializable;

public class Character implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int survivalDays;
    private float stamina;
    private float fatigue; // Zmeczenie postaci (wymog snu)

    public Character(String name) {
        this.name = name;
        this.survivalDays = 0;
        this.stamina = 100.0f;
        this.fatigue = 0.0f;
    }

    public void updateStats(float deltaTime) {
        // Narastanie zmeczenia postaci w czasie survivalu
        this.fatigue += 0.01f * deltaTime;
        if (this.fatigue > 100.0f) this.fatigue = 100.0f;
    }

    public String getName() { return name; }
    public int getSurvivalDays() { return survivalDays; }
    public void incrementDays() { this.survivalDays++; }
    public float getStamina() { return stamina; }
    public void setStamina(float stamina) { this.stamina = stamina; }
    public float getFatigue() { return fatigue; }
}