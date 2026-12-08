package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;

/**
 * The first scene of the game after the menu.
 */
public class IntroScene extends Scene{
    
    /**
     * Sets the initial description of the scene.
     */
    public IntroScene(){
        super("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.\nYou slowly drifted off to a restless slumber, as your dreams came to you face-to-face…", 0);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        int reg = 50;
        int dialogue = 70;
        Helpers.typewrite(super.getDescription(), reg);
        Helpers.typewrite("??? (in an old, raspy voice): \"Hey. Wake up. Wake up, I said!\"", dialogue);
        Helpers.typewrite("You blink as your vision comes back to you. Standing over you is an old rat, wearing a robe draping down to its feet and a Fu Manchu moustache covering his face. He almost looks like Master Splinter, except different enough to be legally distinguishable.", reg);
        Helpers.typewrite("Splinter Master: \"You're finally awake... took you long enough. What is your name? An old rat deserves to know after watching over you for the past 5 minutes…\"", dialogue);
        Scanner input = gameManager.getInput();
        while (true) {
            System.out.println("(They're asking for your name.)");
            String name = input.next().trim();
            System.out.println("(You're about to tell Splinter Master your name is " + name + ". Are you sure?) (1(Yes)/0(No))");
            int ans = Helpers.tryChoice(input);
            if (ans == 1) {
                player.setName(name);
                break;
            } else if (!(ans == 0)) {
                System.out.println("Invalid choice.");
            }
        }
        Helpers.typewrite("Splinter Master: \"Hmmm... " + player.getName() + "... don't recall a " + player.getName() + ". Let me go check in the back to see if the ancient scrolls speak of a " + player.getName() + "...\"", dialogue);
        Helpers.typewrite("You watch as Splinter Master vanishes into the dark forest. For the first time since waking up, you finally have the opportunity to look around and appreciate your surroundings. To the left of you sits the dark forest. You watch a squirrel scramble up a tree, then promptly fall back down flat on its back, presumably dead. To the right of you stands a massive Jade Palace. A bird sits on the red railing, looking down on you.", reg);
        Helpers.typewrite("After an hour of waiting, you realize that Splinter Master is not coming back. Which direction do you head? (1: Left (Dark Forest) | 2: Right (Jade Palace))", reg);
        boolean reset = true;
        while (reset) {
            switch (Helpers.tryChoice(input)) {
                case 1 -> {
                    reset = false;
                    gameManager.setCurrentSceneID(1);
                    gameManager.displayScene();
                }
                case 2 -> {
                    reset = false;
                    gameManager.setCurrentSceneID(2);
                    gameManager.displayScene();
                } case 9 -> {
                    reset = false;
                    saveManager.saveGame(gameManager.getCurrentSceneID());
                }
                default -> {
                    System.out.println("Oh, you think you're smart, huh? Trying to go a secret third route? Not on my watch. Make up your mind next time and choose left or right.");
                    input.reset();
                }
            }
        }
    }
}