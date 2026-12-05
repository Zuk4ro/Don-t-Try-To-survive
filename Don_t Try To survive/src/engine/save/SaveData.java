package engine.save;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SaveData implements Serializable {
    private static final long serialVersionUID = 1L;

    public String worldName;
    public long seed;
    public float playerX;
    public float playerY;
    public float playerHealth;
    public float playerHunger;
    public List<String> activePerks = new ArrayList<>();

    public SaveData() {
        this.worldName = "SurvivalWorld";
        this.seed = 0L;
        this.playerX = 0.0f;
        this.playerY = 0.0f;
        this.playerHealth = 100.0f;
        this.playerHunger = 100.0f;
    }
}