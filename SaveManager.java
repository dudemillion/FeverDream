import java.io.*;
import java.util.Properties;
public class SaveManager {
    private String userID;

    public SaveManager() {
        userID = "";
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void saveGame(int currentScene) {
        Properties data = new Properties();
        data.setProperty("userID", userID);
        data.setProperty("scene", String.valueOf(currentScene));
        File saveDirectory = new File("saves");
        if (!saveDirectory.exists()) {
            saveDirectory.mkdirs();
        }
        File saveFile = new File("saves", userID + ".properties");
        try (FileOutputStream out = new FileOutputStream(saveFile)) {
            data.store(out, "Dream save");
        } catch (IOException e) {
            System.out.println("Failed to save game, error is " + e.getMessage());
        }
    }

    public int loadGame(String userID) {
        Properties data = new Properties();
        try (InputStream in = new FileInputStream("saves/" + userID + ".properties")) {
            data.load(in);
            System.out.println("Loaded save.");
            return Integer.parseInt(data.getProperty("scene"));
        } catch (IOException e) {
            System.out.println("Failed to load game, error is " + e.getMessage());
            return 1;
        }
    }
}
