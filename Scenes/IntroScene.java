package Scenes;

import java.util.Scanner;
import Utils.Scene;
import Utils.GameManager;
import Utils.SaveManager;
import Utils.Helpers;

public class IntroScene extends Scene{
    
    public IntroScene(){
        super("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.", 0);
        super.addChoice("path 1");
        super.addChoice("path 2");
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        Scanner input = new Scanner(System.in); 
        Helpers.typewrite(super.getDescription(), 50);
    }
}