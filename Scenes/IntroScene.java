package Scenes;

import Utils.*;
import Characters.Player;
import java.util.Scanner;

public class IntroScene extends Scene{
    
    public IntroScene(){
        super("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.\nYou slowly drifted off to a restless slumber, as your dreams came to you face-to-face…", 0);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        int reg = 50;
        int dialogue = 70;
        Helpers.typewrite(super.getDescription(), reg);
        Helpers.typewrite("??? (in an old, raspy voice): \"Hey. Wake up. Wake up, I said!\"", dialogue);
        Helpers.typewrite("You blink as your vision comes back to you. Standing over you is an old rat, wearing a robe draping down to its feet and a Fu Manchu moustache covering his face. He almost looks like Master Splinter, except different enough to be legally distinguishable.", reg);
        Helpers.typewrite("Splinter Master: \"You're finally awake... took you long enough. What is your name? An old rat deserves to know after watching over you for the past 5 minutes…\"", dialogue);
        Scanner input = new Scanner(System.in);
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
        Helpers.typewrite("Splinter Master: \"Hmmm... " + player.getName() + "... don’t recall a " + player.getName() + ". Let me go check in the back to see if the ancient scrolls speak of a " + player.getName() + "...\"", dialogue);
    }
}