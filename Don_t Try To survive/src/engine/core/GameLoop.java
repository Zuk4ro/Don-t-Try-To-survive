package engine.core;

public class GameLoop implements Runnable {
    private final GameEngine engine;
    private boolean running = false;
    private final double updateRate = 1.0 / 60.0; // 60 aktualizacji na sekunde (Tickrate)

    public GameLoop(GameEngine engine) {
        this.engine = engine;
    }

    public synchronized void start() {
        if (running) return;
        running = true;
        Thread gameThread = new Thread(this, "GameLoopThread");
        gameThread.start();
    }

    public synchronized void stop() {
        if (!running) return;
        running = false;
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double accumulator = 0.0;

        while (running) {
            long currentTime = System.nanoTime();
            double elapsedTime = (currentTime - lastTime) / 1000000000.0;
            lastTime = currentTime;
            accumulator += elapsedTime;

            // Aktualizacja czasu globalnego
            Time.update();

            // Staly krok aktualizacji logiki (zabezpiecza fizyke przed przenikaniem ścian przy spadkach FPS)
            while (accumulator >= updateRate) {
                engine.update();
                accumulator -= updateRate;
            }

            // Renderowanie (tylko jesli nie jestesmy w trybie serwera headless)
            if (!java.awt.GraphicsEnvironment.isHeadless()) {
                engine.render();
            }

            // Ogranicznik zuzycia procesora, aby serwer nie pobieral 100% CPU w pustej petli
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                System.err.println("[GameLoop] Petla gry zostala przerwana.");
                running = false;
            }
        }
    }
}