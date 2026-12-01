import java.util.Scanner;
public class GameManager {
    public void startGame(Scanner input) {
        Scene[] scenes = new Scene[15];
        Choice[] choices = new Choice[]{new Choice("You jumped", "Jump", 2), new Choice("You sat", "Sit", 2)};
        scenes[0] = new Scene("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.", choices, 1);
        for (Scene scene : scenes) {
            scene.playScene(input);
        }
    }
}
