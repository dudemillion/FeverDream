import java.util.Scanner;
public class GameManager {
    public void startGame(Scanner input) {
        Scene[] scenes = new Scene[15];
        Choice[] choices = new Choice[]{new Choice("You jumped", "Jump", 2), new Choice("You sat", "Sit", 2)};
        scenes[0] = new Scene("Test scene.. Hello world!", choices, 1);
        for (Scene scene : scenes) {
            scene.playScene(input);
        }
    }
}
