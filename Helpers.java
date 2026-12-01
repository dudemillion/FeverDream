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
    
    public static void typewrite(String sentence, int speed) {
        char[] sentenceArray = sentence.toCharArray();
        try {
            for (char letter : sentenceArray) {
                if (letter == '.' || letter == '!' || letter == '?') {
                    System.out.print(letter);
                    Thread.sleep(speed+300);
                } else if (letter == ',') {
                    System.out.print(letter);
                    Thread.sleep(speed+100);
                } else {
                    System.out.print(letter);
                    Thread.sleep(speed);
                }
            }
            System.out.println();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}