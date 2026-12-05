package engine.core;

import engine.entities.EntityManager;
import engine.entities.Player;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 7777;
    private static final EntityManager entityManager = new EntityManager();
    private static int idCounter = 1;
    private static boolean isRunning = true;

    public static void main(String[] args) {
        System.out.println("[SERWER] Uruchamianie serwera dedykowanego na porcie: " + PORT);
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("[SERWER] Serwer działa i czeka na graczy...");

            // Główna pętla akceptowania połączeń od klientów
            while (isRunning) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("[SERWER] Nowe połączenie sieciowe z adresu: " + clientSocket.getRemoteSocketAddress());

                    // Tworzenie nowego gracza (czysta Java - uproszczony konstruktor)
                    int playerId = idCounter++;
                    Player player = new Player(playerId, "Gracz_" + playerId);
                    
                    // Rejestracja w menedżerze bytów
                    entityManager.addPlayer(player);

                    // Odpalenie osobnego wątku obsługi tego klienta (ClientHandler)
                    ClientHandler handler = new ClientHandler(clientSocket, player);
                    new Thread(handler, "ClientHandler-" + player.getName()).start();

                } catch (IOException e) {
                    System.err.println("[SERWER] Błąd przy akceptowaniu połączenia: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("[SERWER] Fatalny błąd serwera (port zajęty?): " + e.getMessage());
        }
    }

    public static EntityManager getEntityManager() {
        return entityManager;
    }

    public static void stopServer() {
        isRunning = false;
    }
}