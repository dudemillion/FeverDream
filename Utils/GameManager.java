package Utils;

//import java.util.Scanner;
import java.util.ArrayList;
import java.util.Scanner;
import Scenes.*;
import Characters.Player;

/**
 * Handles the flow of the game.
 */
public class GameManager {

    private int currentSceneID;
    private ArrayList<Scene> scenes = new ArrayList<Scene>();
    private SaveManager saveManager = new SaveManager();
    private Player player = new Player("No Name");
    private Scanner input = new Scanner(System.in);

    /**
     * Adds all the necessary scenes to the ArrayList and sets the scene to the first one.
     */
    public GameManager() {
        this.currentSceneID = 0;
        scenes.add(new IntroScene());
        scenes.add(new DarkForestScene());
        scenes.add(new JadePalaceScene());
        scenes.add(new HomeDepotIntroScene());
        scenes.add(new HomeDepotSceneTwo());
        scenes.add(new EndCreditScene());
        scenes.add(new McDonalds());
        scenes.add(new Hoshpital());
        scenes.add(new WhiteCastleScene());
        scenes.add(new ChessScene());
        scenes.add(new FinalBattleScene());
    }

    /**
     * Gets the current scene ID.
     * @return The scene ID.
     */
    public int getCurrentSceneID() {
        return currentSceneID;
    }

    /**
     * Gets the scanner.
     * @return The scanner.
     */
    public Scanner getInput() {
        return input;
    }

    /**
     * Sets the current scene ID to a new value.
     * @param currentSceneID The new value.
     */
    public void setCurrentSceneID(int currentSceneID) {
        this.currentSceneID = currentSceneID;
    }

    /**
     * Gets the player.
     * @return The player.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Gets the current scene ID and plays the scene that has the same scene ID.
     */
    public void displayScene() {
        for (Scene scene : scenes) {
            if (scene.getSceneId() == currentSceneID) {
                scene.playScene(this, saveManager, player);
                return;
            }
        }
    }

    /**
     * The menu. Allows players to save or load a save. Otherwise, get a user ID to save later on, then start the game.
     */
    public void startSequence() {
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
