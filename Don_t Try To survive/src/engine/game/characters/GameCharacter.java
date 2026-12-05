package engine.game.characters;

import java.util.ArrayList;
import java.util.List;

public abstract class GameCharacter {
    protected String professionName;
    protected float movementSpeedModifier = 1.0f;
    protected float carryWeightMax = 40.0f;
    protected float panicIncreaseRate = 1.0f;
    protected List<String> activeTraits = new ArrayList<>();

    public GameCharacter(String professionName) {
        this.professionName = professionName;
    }

    public void addTrait(String traitName, boolean isPositive) {
        activeTraits.add((isPositive ? "[+]" : "[-]") + " " + traitName);
    }

    public float getMovementSpeedModifier() {
        return movementSpeedModifier;
    }

    public void displayCharacterStats() {
        System.out.println("Klasa: " + professionName);
        System.out.println("Modyfikator prędkości: " + movementSpeedModifier);
        System.out.println("Max Udźwig: " + carryWeightMax + " kg");
        System.out.println("Przyrost paniki: " + panicIncreaseRate + "x");
        System.out.println("Cechy: " + String.join(", ", activeTraits));
    }
}