package engine.input;

import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

public class KeyBindings {
    private final Map<String, Integer> bindings = new HashMap<>();

    public KeyBindings() {
        // Domyslne mapowanie klawiszy sterowania (jak w Project Zomboid)
        bindings.put("MOVE_UP", KeyEvent.VK_W);
        bindings.put("MOVE_DOWN", KeyEvent.VK_S);
        bindings.put("MOVE_LEFT", KeyEvent.VK_A);
        bindings.put("MOVE_RIGHT", KeyEvent.VK_D);
        bindings.put("RUN", KeyEvent.VK_SHIFT);
        bindings.put("INTERACT", KeyEvent.VK_E);
        bindings.put("INVENTORY", KeyEvent.VK_I);
    }

    public int getKeyCode(String action) {
        return bindings.getOrDefault(action, KeyEvent.VK_UNDEFINED);
    }

    public void remap(String action, int newKeyCode) {
        if (bindings.containsKey(action)) {
            bindings.put(action, newKeyCode);
            System.out.println("[KeyBindings] Przemapowano akcje: " + action + " na klawisz: " + KeyEvent.getKeyText(newKeyCode));
        }
    }
}