package engine.core;

import engine.graphics.Renderer;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;

public class GameWindow extends JFrame {
    private final GameEngine engine;
    private final Renderer renderer;
    
    // Stałe wymiary kafelka izometrycznego przekazywane do kalkulacji kamery
    private final int tileWidth = 64;
    private final int tileHeight = 32;

    public GameWindow(GameEngine engine) {
        this.engine = engine;
        this.renderer = new Renderer();

        setTitle("Don't Try To Survive - Build 28 Isometric Clone");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        // Panel rysowania mapy i jednostek
        JPanel gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                
                float cameraX = 0;
                float cameraY = 0;
                
                if (engine.getPlayer() != null) {
                    float pX = engine.getPlayer().getWorldX();
                    float pY = engine.getPlayer().getWorldY();
                    
                    // Poprawna transformacja kamery izometrycznej 2.5D śledzącej współrzędne świata gracza
                    cameraX = (pX - pY) * (tileWidth / 2);
                    cameraY = (pX + pY) * (tileHeight / 2);
                }

                // Renderowanie zsynchronizowanej sceny
                renderer.render(g2d, engine, getWidth(), getHeight(), cameraX, cameraY);
            }
        };

        gamePanel.setPreferredSize(new Dimension(1280, 720));
        add(gamePanel);
        pack();
        setLocationRelativeTo(null);

        // Aktywacja słuchacza zdarzeń klawiatury wejściowej z pakietu engine.input
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(engine.getInputHandler());

        // Wątek odświeżania okna - stabilne 60 ticków symulacji i renderu
        Thread repaintThread = new Thread(() -> {
            while (engine.isRunning()) {
                engine.update();
                gamePanel.repaint();
                try {
                    Thread.sleep(16);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        
        setVisible(true);
        repaintThread.start();
    }
}