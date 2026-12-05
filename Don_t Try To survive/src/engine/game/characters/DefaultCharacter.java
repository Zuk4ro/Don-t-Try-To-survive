package engine.game.characters;

public class DefaultCharacter extends GameCharacter {
    public DefaultCharacter() {
        super("Policjant");
        this.movementSpeedModifier = 1.05f;
        this.panicIncreaseRate = 0.7f;
        
        addTrait("Celne Oko", true);
        addTrait("Nastrojowy", false);
    }
}