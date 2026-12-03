package Utils;
import java.io.*;
import java.util.Properties;
/**
 * Does all the saving and loading work.
 */
public class SaveManager {
    private String userID;

     /**
      * Creates a new SaveManager. By default, userID is set to an empty string.
      */
    public SaveManager() {
        userID = "";
    }

    /**
     * Sets the userID to a new value.
     * @param userID The user ID.
     */
    public void setUserID(String userID) {
        this.userID = userID;
    }

    /**
     * Saves the game using Properties. Stores the current scene the player is on.
     * Catches IO exceptions and returns the issue to the user.
     * @param currentScene The scene the player is currently on.
     */
    public void saveGame(int currentScene) {
        System.out.println("Thank you for playing. Saving...");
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
            System.out.println("Saved. Exiting...");
            System.exit(0);
        } catch (IOException e) {
            System.out.println("Failed to save game, error is " + e.getMessage());
        }
    }

    /**
     * Loads the game using Properties as well. Sets the current scene to the saved scene ID.
     * @param userID The user ID.
     * @return The scene that was loaded.
     * @throws IOException If the file is not found, the method throws IOException, caught in GameManager.java.
     */
    public int loadGame(String userID) throws IOException {
        Properties data = new Properties();
        InputStream in = new FileInputStream("saves/" + userID + ".properties");
        data.load(in);
        System.out.println("Loaded save.");
        return Integer.parseInt(data.getProperty("scene"));
    }
}
