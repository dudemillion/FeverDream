package Utils;

//import java.util.Scanner;
import java.util.ArrayList;
import java.util.Scanner;

import Scenes.IntroScene;
import Scenes.TestSceneTwo;
import Scenes.PathOne;
import Scenes.PathTwo;

public class GameManager {

    private int currentSceneID;
    private ArrayList<Scene> scenes = new ArrayList<Scene>();
    private SaveManager saveManager = new SaveManager();

    public GameManager() {
        this.currentSceneID = 0;
        scenes.add(new IntroScene());
        scenes.add(new TestSceneTwo());
        //scenes.add(new PathOne());
        scenes.add(new PathTwo());
    }

    public int getCurrentSceneID() {
        return currentSceneID;
    }

    public void setCurrentSceneID(int currentSceneID) {
        this.currentSceneID = currentSceneID;
    }

/*
    public void setScenes(ArrayList<Scene> scenes) {
        this.scenes = scenes;
    }
*/

    public void displayScene() {
        for (Scene scene : scenes) {
            System.out.println("Checking " + scene.getSceneId() + " and " + currentSceneID);
            if (scene.getSceneId() == currentSceneID) {
                scene.playScene(this, saveManager);
                return;
            }
        }
    }

    public void startSequence(Scanner input) {
        boolean inMenu = true;
        while (true) {
            System.out.println("Welcome to Fever Dream by SINN! Would you like to load a game or start a new game?");
            System.out.println("[1] Load Game");
            System.out.println("[2] New Game");
            int choice = Helpers.tryChoice(input);
            if (choice == 1) {
                while (true) {
                    input.nextLine();
                    System.out.println("Please enter your UserID, or enter an empty string to return.");
                    String choice2 = input.nextLine();
                    if (choice2.isEmpty()) {
                        break;
                    } else {
                        try {
                            int loadedScene = saveManager.loadGame(choice2);
                            System.out.println(loadedScene);
                            for (Scene scene : scenes) {
                                if (scene.getSceneId() == loadedScene) {
                                    this.setCurrentSceneID(loadedScene);
                                    displayScene();
                                    inMenu = false;
                                }
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Failed to load save: " + e.getMessage());
                            break;
                        }

                    }
                }
                if (!inMenu) {
                    break;
                }
            } else if (choice == 2) {
                while (true) {
                    System.out.println("Enter an ID for the save.");
                    String choice3 = input.next();
                    if (choice3.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                    } else {
                        while (true) {
                            System.out.println("You named the save " + choice3 + ". Is this okay? (1(Yes)/0(No))");
                            int ans = Helpers.tryChoice(input);
                            if (ans == 1) {
                                inMenu = false;
                                saveManager.setUserID(choice3);
                                System.out.println("Saved User ID.");
                                displayScene();
                                break;
                            } else if (ans == 0) {
                                inMenu = true;
                                System.out.println("Going back...");
                                break;
                            } else {
                                inMenu = true;
                                System.out.println("Unrecognized number.");
                            }
                        }
                        if (!inMenu) {
                            break;
                        }
                    }
                }
                break;
            } else {
                System.out.println("Please enter a valid option.");
            }
        }
    }
}
