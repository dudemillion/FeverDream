package Scenes;

import Characters.Player;
import Utils.*;

/**
 * The jade palace scene.
 */
public class JadePalaceScene extends Scene{
    
    /**
     * Sets the initial description of the scene.
     */
    public JadePalaceScene(){
        super("You open the Jade Palace doors, when an invisible force suddenly pushes you inside, closing the doors behind you.", 2);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        int reg = 50;
        Helpers.typewrite(super.getDescription(), reg);
        gameManager.setCurrentSceneID(3);
        gameManager.displayScene();
    }
}