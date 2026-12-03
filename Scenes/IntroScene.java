package Scenes;

import Utils.*;

public class IntroScene extends Scene{
    
    public IntroScene(){
        super("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.\nYou slowly drifted off to a restless slumber, as your dreams came to you face-to-face…", 0);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        int reg = 50;
        int dialogue = 70;
        Helpers.typewrite(super.getDescription(), reg);
        System.out.print("??? (in an old, raspy voice):");
        Helpers.typewrite(" \"Hey. Wake up. Wake up, I said!\"", dialogue);
    }
}