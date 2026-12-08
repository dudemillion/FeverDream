package Scenes;

import Characters.Player;
import Utils.*;

/**
 * The end credits scene. ID 10.
 * EndCreditScene
 */
public class EndCreditScene extends Scene{
    
    /**
     * Sets the initial description of scene.
     */
    public EndCreditScene(){
        super("THE END.\nCredits:\nKanye West\nSerena Rogers\nNikhil Bhalla\nIniya Rathinakumar\nNicholas Foles\nAnd you. Thank you.", 10);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override 
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int reg = 50;
        Helpers.typewrite(getDescription(), reg);
    }
}