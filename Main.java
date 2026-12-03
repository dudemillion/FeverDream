import Utils.GameManager;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      GameManager gameManager = new GameManager();
      gameManager.startSequence(input);
    }
}
