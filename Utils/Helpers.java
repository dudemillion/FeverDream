package Utils;
import java.util.Scanner;
import java.util.InputMismatchException;
/**
 * Overall helpful functions that are used throughout the program.
 */
public class Helpers {
    /**
     * Gets the player's input and ensures that what the player enters is an integer.
     * @param input The player's input
     * @return The integer that is entered.
     */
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

    /**
     * Gets the player's input and ensures that what the player enters is an integer.
     * Adds a customEx argument to allow custom prints on exception.
     * @param input The player's input
     * @param customEx The custom string to print.
     * @return The integer that is entered.
     */
    public static int tryChoice(Scanner input, String customEx) {
        while (true) {
            try {
                int choice = input.nextInt();
                return choice;
            } catch (InputMismatchException e) {
                System.out.println(customEx);
                input.nextLine();
            }
        }
    }
    
    /**
     * Gets the player's input and ensures that what the player enters is an integer.
     * Adds a customEx argument to allow custom prints on exception, typewriting it.
     * @param input The player's input
     * @param customEx The custom string to print.
     * @param speed The speed to typewrite at.
     * @return The integer that is entered.
     */
    public static int tryChoice(Scanner input, String customEx, int speed) {
        while (true) {
            try {
                int choice = input.nextInt();
                return choice;
            } catch (InputMismatchException e) {
                typewrite(customEx, speed);
                input.nextLine();
            }
        }
    }

    /**
     * Typewriter function. Prints each character of the given sentence in the given speed, and slows down at punctuation.
     * @param sentence The sentence to print.
     * @param speed How fast to type the sentence.
     */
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
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}