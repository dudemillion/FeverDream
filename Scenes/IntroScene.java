package Scenes;

import Utils.*;

public class IntroScene extends Scene{
    
    public IntroScene(){
        super("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.\nYou slowly drifted off to a restless slumber, as your dreams came to you face-to-face…", 0);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        Helpers.typewrite(super.getDescription(), 50);
    }
}