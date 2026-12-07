package Scenes;

import Characters.Player;
import Utils.*;

public class JadePalaceScene extends Scene{
    
    public JadePalaceScene(){
        super("You open the Jade Palace doors, when an invisible force suddenly pushes you inside, closing the doors behind you.", 2);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        int reg = 50;
        Helpers.typewrite(super.getDescription(), reg);
        gameManager.setCurrentSceneID(3);
        gameManager.displayScene();
    }
}