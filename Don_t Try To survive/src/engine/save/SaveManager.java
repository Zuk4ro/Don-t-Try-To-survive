package engine.save;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SaveManager {
    private final String saveDirectory = "saves/";

    public SaveManager() {
        File dir = new File(saveDirectory);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    /**
     * Zapisuje stan gry do pliku binarnego.
     */
    public void saveGame(String saveName, SaveData data) {
        String fullPath = saveDirectory + saveName + ".dat";
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fullPath))) {
            oos.writeObject(data);
            System.out.println("[SaveManager] Gra zapisana pomyslnie w: " + fullPath);
        } catch (Exception e) {
            System.err.println("[SaveManager] Blad podczas zapisu gry: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Wczytuje stan gry z dysku.
     */
    public SaveData loadGame(String saveName) {
        String fullPath = saveDirectory + saveName + ".dat";
        File saveFile = new File(fullPath);
        if (!saveFile.exists()) {
            System.err.println("[SaveManager] Nie znaleziono pliku zapisu: " + fullPath);
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fullPath))) {
            SaveData data = (SaveData) ois.readObject();
            System.out.println("[SaveManager] Gra wczytana pomyslnie z: " + fullPath);
            return data;
        } catch (Exception e) {
            System.err.println("[SaveManager] Blad podczas wczytywania gry: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}