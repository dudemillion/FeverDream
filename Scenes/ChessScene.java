package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;

/**
 * Chess scene.
 */
public class ChessScene extends Scene{

    /**
     * Sets the initial description of the scene.
     */
    public ChessScene () { 
        super("You wake up in an auditorium. In front of you lies a chess board. You presumably are winning because you're no loser. Right? The current set up is: Black King H8, White King H6, Black Queen C7, White Queen E7. White to move. What's your move? (1: Qf8# | 2: Qxc7 | 3: Knock your own king off the board)", 8);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int reg = 50;
        Helpers.typewrite(super.getDescription(), reg);
        Scanner input = gameManager.getInput();
        boolean reset = true;
        while (reset) {
            switch (Helpers.tryChoice(input)) {
                case 1 -> {player.takeDamage(20); Helpers.typewrite("You checkmate him and he collapses to the ground dejectedly. He sulks away as confetti rains down onto you. However, because it’s paper confetti, the paper cuts you all over your body. You take 20 damage and now have " + player.getHP() + " HP.", reg); reset = false;}

                case 2 -> {Helpers.typewrite("Your opponent stares at the board then laughs. You have just fallen for his trap piece! You watch as your king is taken by the bishop on D10. You walk away dejected, but as you turn around to watch the confetti, you see your opponent getting cut by the paper. Maybe you made the right move.", reg); reset = false;}

                case 3 -> {Helpers.typewrite("Your opponent laughs as you make your move. You are ridiculed as a coward for doing such a move. You managed to grasp defeat from the jaws of victory. As you sulk away, you turn around to see paper confetti fall from the ceiling. You watch as it falls onto your opponent. The confetti starts cutting him, though, so maybe losing was the right choice.", reg); reset = false;}

                case 9 -> {reset = false; saveManager.saveGame(gameManager.getCurrentSceneID());}

                default -> {System.out.println("Please enter a valid answer."); input.reset();}
            }
        }
        
        gameManager.setCurrentSceneID(9);
        gameManager.displayScene();
    }
}