package survival.manager;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SaveManager {
    private static final String SAVE_FILE = "survival_progress.dat";
    private final Path savePath;

    public SaveManager() {
        this.savePath = Paths.get(System.getProperty("user.home"), SAVE_FILE);
    }

    public ProgressData loadProgress() {
        File file = savePath.toFile();
        if (!file.exists()) {
            return new ProgressData(1);
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (ProgressData) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ProgressData(1);
        }
    }

    public void saveProgress(ProgressData data) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(savePath.toFile()))) {
            out.writeObject(data);
        } catch (IOException e) {
            System.err.println("Failed to save progress: " + e.getMessage());
        }
    }

    public void resetProgress() {
        saveProgress(new ProgressData(1));
    }
}
