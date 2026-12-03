package Scenes;

import Utils.Scene;
import Utils.GameManager;
import Utils.SaveManager;
import Utils.Helpers;

public class IntroScene extends Scene{
    
    public IntroScene(){
        super("It was a dark night, not a star to be seen in the night sky. After a long day of school, you decided it was time to sleep. After all, you had school tomorrow.", 0);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        Helpers.typewrite(super.getDescription(), 50);
    }
}