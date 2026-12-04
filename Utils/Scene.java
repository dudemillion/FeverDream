//import java.util.Scanner;
package Utils;

import Characters.Player;
import java.util.ArrayList;

public abstract class Scene /*implements Comparable<Scene>*/ {
    private String description;
    private ArrayList<String> choices = new ArrayList<String>();
    private int sceneID;

    public Scene (String description, int sceneID){
        this.description = description;
        this.sceneID = sceneID;
    }

    public int getSceneId() {
        return sceneID;
    }

    public void setSceneId(int sceneID) {
        this.sceneID = sceneID;
    }

    public String getDescription(){
        return description;
    }

    public ArrayList<String> getChoices() {
        return choices;
    }

    public void addChoice(String choice){
        choices.add(choice);
    }

    //used to print what is in the scene and calls gameManager to change currentSceneID to the specified scene (this is how we move from scene to scene)
    public abstract void playScene(GameManager gameManager, SaveManager saveManager, Player player);
}
