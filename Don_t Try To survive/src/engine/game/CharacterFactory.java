package engine.game;

import engine.entities.Player;

public class CharacterFactory {

    /**
     * Tworzy postac o profilu "Zawodowy Zolnierz" (Silny, ale szybciej gloduje).
     */
    public static Player createSoldierArchetype(String uniqueId) {
        Player player = new Player(uniqueId);
        
        // Przypisanie perkow z modulu przez ID tekstowe
        player.addPerk("STRONG");
        player.addPerk("EAGLE_EYE");
        player.addPerk("ASTHMATIC"); // Negatywny dla balansu punktowego
        
        System.out.println("[CharacterFactory] Wygenerowano postac zolnierza: " + uniqueId);
        return player;
    }

    /**
     * Tworzy postac o profilu "Atleta" (Szybki, dobrze biega, ale slaby w walce wręcz).
     */
    public static Player createAthleteArchetype(String uniqueId) {
        Player player = new Player(uniqueId);
        
        player.addPerk("ATHLETIC");
        player.addPerk("WEAK");
        
        System.out.println("[CharacterFactory] Wygenerowano postac atlety: " + uniqueId);
        return player;
    }
}