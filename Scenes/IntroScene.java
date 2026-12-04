package Scenes;

import Characters.Player;
import Utils.*;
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
        System.out.print("??? (in an old, raspy voice):");
        Helpers.typewrite(" \"Hey. Wake up. Wake up, I said!\"", dialogue);
        Helpers.typewrite("You blink as your vision comes back to you. Standing over you is an old rat, wearing a robe draping down to its feet and a Fu Manchu moustache covering his face. He almost looks like Master Splinter, except different enough to be legally distinguishable.", reg);
        Helpers.typewrite("\"You're finally awake… took you long enough. What is your name? An old rat deserves to know after watching over you for the past 5 minutes…\"", dialogue);
        Helpers.typewrite("[]Name: ", dialogue);
        Scanner input = new Scanner(System.in);
        player.setName(input.next().trim());
        
    }
}