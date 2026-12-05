package engine.game.characters;

public class FastGatherer extends GameCharacter {
    public FastGatherer() {
        super("Goniec miejski");
        this.movementSpeedModifier = 1.25f;
        this.carryWeightMax = 25.0f;
        this.panicIncreaseRate = 1.5f;

        addTrait("Szybki jak błyskawica", true);
        addTrait("Słaba budowa ciała", false);
        addTrait("Agorafobia", false);
    }
}