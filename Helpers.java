import java.util.Scanner;
import java.util.InputMismatchException;
public class Helpers {
    public static int tryChoice(Scanner input) {
        while (true) {
            try {
                int choice = input.nextInt();
                return choice;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
            }
        }
    }
}
