package main;

import engine.core.GameEngine;
import javax.swing.JFrame;
import java.awt.GraphicsEnvironment;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main {
    public static void main(String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("[SERVER] Uruchamianie serwera dedykowanego (Headless Mode)...");
            GameEngine serverEngine = new GameEngine();
            serverEngine.startGame();
            
            new Thread(() -> {
                while (serverEngine.isRunning()) {
                    serverEngine.updateGame();
                    try {
                        Thread.sleep(16); 
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
            return;
        }

        System.out.println("[CLIENT] Uruchamianie interfejsu graficznego klienta izometrycznego...");
        JFrame window = new JFrame("Don't Try To Survive - Build 28 Isometric Clone");
        
        // Tworzymy główny silnik będący zarazem komponentem graficznym
        GameEngine gameEngine = new GameEngine();
        
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.add(gameEngine);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        // Zapewniamy automatyczne przywracanie fokusu klawiatury przy kliknięciu myszką
        gameEngine.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                gameEngine.requestFocusInWindow();
            }
        });

        // Przekazujemy fokus na okno gry i odpalamy pętlę silnika
        gameEngine.requestFocusInWindow();
        gameEngine.startGame();
    }
}