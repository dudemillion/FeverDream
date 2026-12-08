package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;

/**
 * The second home depot scene.
 */
public class HomeDepotSceneTwo extends Scene {
    /**
     * Sets the initial description of the scene.
     */
    public HomeDepotSceneTwo() {
        super("Having no choice but to do as Kanye says, you venture on into the aisles of the Home Depot. You look down the aisles, yet every item is everything but paper. Cherrywood firewood, wood shavings bagged like potato chips, a 0.00001 volt lightbulb, a fishing pole shaped like the fibonacci sequence. Finally, you find it. The perfect paper. But standing in front of it is Kanye... but not quite Kanye...", 4);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override 
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int reg = 50;
        int dialogue = 70;
        int losses = 0;
        Scanner input = gameManager.getInput();
        Helpers.typewrite(getDescription(), reg);
        Helpers.typewrite("Tremble, fool! For it is I, Kanye East, Kanye West's evil twin brother! Mwahahaha! You want this paper? Too bad! Go, my paper underling—annihlate this fool!", dialogue);
        Helpers.typewrite("You watch as the paper flies towards you, malicious intent written all over its face. Like, actually, the words \"malicious intent\" was scribbled all on it. Suddenly, the paper stops just short of your stomach. It holds out a paper-y fist—an obvious challenge in a duel of rock paper scissors. You hold out your fist, ready to meet it in battle. Rock, Paper, Scissors...!", dialogue);
        boolean reset = true;
        while (reset) {
            Helpers.typewrite("Choose your move! (1: Rock | 2: Paper | 3: Scissors)", reg);
            int ans = Helpers.tryChoice(input);
            switch (ans) {
                case 1 -> {
                    Helpers.typewrite("You keep your fist balled. The paper hand stays as a fist too. A tie?! Play again! Rock, paper, scissors…!", dialogue);
                    input.reset();
                }
                case 2 -> {
                    Helpers.typewrite("You flatten your hand, signaling paper. The paper hand stays as a fist, signaling rock. You cover the paper fist as Kanye East fades away, defeated by who he once called a fool. You've obtained paper mache!", dialogue);
                    reset = false;
                    gameManager.setCurrentSceneID(5);
                    gameManager.displayScene();
                }
                case 3 -> {
                    int damage = (int) (Math.random() * 16) + 5;
                    losses++;
                    gameManager.getPlayer().setHP(gameManager.getPlayer().getHP() - damage);
                    Helpers.typewrite("You split your pointer finger and middle finger, showing scissors. The paper hand stays as a fist, showing rock. Kanye East laughs as the paper hand crushes your hand. You've taken " + damage + " damage and you now have " + gameManager.getPlayer().getHP() + " HP. But you do not accept defeat as the ending! You challenge again! Rock, paper, scissors…!", dialogue);
                    if (gameManager.getPlayer().getHP() <= 0) {
                        Helpers.typewrite("Your defeats were many, and your victories were none. Kanye East laughs as your vision slowly fades to black…", dialogue);
                        reset = false;
                        gameManager.setCurrentSceneID(10);
                        gameManager.displayScene();
                    }
                    input.reset();
                }
                case 9 -> {
                    reset = false;
                    saveManager.saveGame(gameManager.getCurrentSceneID());
                }
                default -> {
                    System.out.println("Invalid choice.");
                    input.reset();
                }
            }
        }
    }
}