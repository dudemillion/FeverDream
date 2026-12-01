import java.util.Scanner;
import java.util.ArrayList;
public class GameManager {
    public void startGame(Scanner input) {
        System.out.println("Welcome to Fever Dream by SINN! Would you like to load a game or start a new game?");
        System.out.println("[1] Load Game");
        System.out.println("[2] New Game");
        while (true) {
            int choice = Helpers.tryChoice(input);
            if (choice == 1) {
                // interface with savemanager for ts
                break;
            } else if (choice == 2) {
                break;
            } else {
                System.out.println("Please enter a valid option.");
            }
        }
        ArrayList<Scene> scenes = new ArrayList<Scene>();
        ArrayList<Choice> choices = new ArrayList<Choice>();
        choices.add(new Choice("You jumped", "Jump", 2));
        choices.add(new Choice("You sat", "Sit", 2));
        scenes.add(new Scene("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.", 1));
        scenes.add(new Scene("You slowly drifted off to a restless slumber, as you dreams came to you face-to-face...", 2));
        for (Scene scene : scenes) {
            scene.playScene(input);
        }
    }
}
