//import java.util.Scanner;
package Utils;

import Characters.Player;
import java.util.ArrayList;

/**
 * The parent scene class. Implements comparable to sort scenes from first (lowest ID) to last (highest ID)
 */
public abstract class Scene implements Comparable<Scene> {
    private String description;
    private ArrayList<String> choices = new ArrayList<String>();
    private int sceneID;

    /**
     * Creates a new scene with a description and its corresponding ID.
     * @param description The initial description of the scene.
     * @param sceneID The scene's ID.
     */
    public Scene (String description, int sceneID){
        this.description = description;
        this.sceneID = sceneID;
    }

    /**
     * Gets this scene's ID.
     * @return This scene's ID.
     */
    public int getSceneId() {
        return sceneID;
    }

    /**
     * Sets this scene's ID to a new ID.
     * @param sceneID The new ID.
     */
    public void setSceneId(int sceneID) {
        this.sceneID = sceneID;
    }

    /**
     * Gets the description of this scene.
     * @return The description.
     */
    public String getDescription(){
        return description;
    }

    /**
     * Compares scenes using their scene ID.
     * @param otherScene The other scene to compare to.
     * @return 0 if they're the same scene, 1 if this scene is before the given scene, or -1 if this scene is after the given scene.
     */
    @Override 
    public int compareTo(Scene otherScene) {
        if (this.sceneID > otherScene.getSceneId()) {
            return 1;
        } else if (this.sceneID == otherScene.getSceneId()) {
            return 0;
        } else {
            return -1;
        }
    } 

    /**
     * Method to play scenes. Each scene will have its own implementation.
     * @param gameManager The game manager.
     * @param saveManager The save manager.
     * @param player The player.
     */
    public abstract void playScene(GameManager gameManager, SaveManager saveManager, Player player);
}
