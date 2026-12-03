package Scenes;

import Utils.Scene;
import Utils.GameManager;
import Utils.SaveManager;
import Utils.Helpers;

public class IntroSceneTwo extends Scene{
    
    public IntroSceneTwo(){
        super("You slowly drifted off to a restless slumber, as your dreams came to you face-to-face…", 0);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        Helpers.typewrite(super.getDescription(), 50);
    }
}