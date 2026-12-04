package Scenes;

import Utils.*;
import Characters.Player;

public class IntroSceneTwo extends Scene{
    
    public IntroSceneTwo(){
        super("You slowly drifted off to a restless slumber, as your dreams came to you face-to-face…\n", 0);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        Helpers.typewrite(super.getDescription(), 50);
    }
}