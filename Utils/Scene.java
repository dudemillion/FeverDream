//import java.util.Scanner;
package Utils;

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
    public abstract void playScene(GameManager gameManager, SaveManager saveManager);

/*
    public Scene(String description, Choice[] choices, int sceneID) {
        this.description = description;
        this.choices = choices;
        this.sceneID = sceneID;
    }

    public Scene(String description, int sceneID) {
        this.description = description;
        this.choices = new Choice[0];
        this.sceneID = sceneID;
    }

    public String getDescription() {
        return description;
    }

    public Choice[] getChoices() {
        return choices;
    }

    public int getSceneID() {
        return sceneID;
    }

    public void setDescription(String description) {
        if (!description.isEmpty()) {
            this.description = description;
        } else {
            System.out.println("Description cannot be empty.");
        }
    }

    public void setChoices(Choice[] choices) {
        this.choices = choices;
    }

    public void setSceneID(int sceneID) {
        this.sceneID = sceneID;
    }

    public void doChoice(Choice choice) {
        System.out.println(choice.getResult());
    }

    public void playScene(Scanner input, SaveManager saveManager) {
        Helpers.typewrite(this.getDescription(), 50);
        for (int i = 0; i<this.getChoices().length; i++) {
            System.out.println("[" + (i+1) + "] " + this.getChoices()[i].getName());
        }
        while (true) {
            if (this.getChoices().length == 0) {
                break;
            }
            int choice = Helpers.tryChoice(input);
            if (choice == 9) {
                System.out.println("Saving...");
                saveManager.saveGame(this.sceneID);
                System.out.println("Thank you for playing.");
                System.exit(0);
            }
            if (choice >= 1 && choice <= this.getChoices().length) {
                doChoice(getChoices()[choice-1]);
                break;
            } else {
                System.out.println("Choice out of range of given choices.");
            }
        }
    }

    @Override 
    public int compareTo(Scene otherScene) {
        if (this.sceneID < otherScene.sceneID) {
            return -1;
        } else if (this.sceneID == otherScene.sceneID) {
            return 0;
        } else {
            return 1;
        }
    }
    */
}
