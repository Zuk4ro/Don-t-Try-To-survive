package engine.core;

public class Time {
    private static float deltaTime = 0.0f;
    private static long lastTime = System.nanoTime();
    private static float timeScale = 1.0f;

    /**
     * Aktualizuje czas delty. Wywolywane na poczatku kazdej iteracji petli gry.
     */
    public static void update() {
        long currentTime = System.nanoTime();
        // Konwersja nanosekund na sekundy
        deltaTime = ((currentTime - lastTime) / 1000000000.0f) * timeScale;
        lastTime = currentTime;

        // Zapobieganie gigantycznym skokom czasu (np. podczas lagów serwera lub ladowania)
        if (deltaTime > 0.1f) {
            deltaTime = 0.1f;
        }
    }

    public static float getDeltaTime() {
        return deltaTime;
    }

    public static void setTimeScale(float scale) {
        timeScale = scale;
    }

    public static float getTimeScale() {
        return timeScale;
    }
}