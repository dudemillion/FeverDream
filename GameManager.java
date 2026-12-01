import java.util.Scanner;
public class GameManager {
    public void startGame(Scanner input) {
        Choice[] choices = new Choice[]{new Choice("You jumped", "Jump", 2), new Choice("You sat", "Sit", 2)};
        Scene intro = new Scene("Test scene.. Hello world!", choices, 1);
        intro.playScene(input);
    }
}
