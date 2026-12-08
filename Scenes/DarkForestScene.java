package Scenes;

import Characters.Player;
import Utils.*;

/**
 * Dark forest scene. ID 1.
 */
public class DarkForestScene extends Scene{
    
    /**
     * Sets the initial description of the scene.
     */
    public DarkForestScene(){
        super("You head to the dark forest. As you pass the squirrel from earlier, you realize it's completely fine. Just sleeping. The trees, however, seem to never sleep. As you walk through the forest, you feel as if eyes are constantly watching you, but whenever you turn around to catch them, no eyes are to be seen...\n Despite the constant feeling of being watched, you trudge forward until you find a suspicious looking tree. The tree has a hole just wide enough for you to crawl into. Having no other direction to go, you crawl into the hole.", 1);
    }

    /**    (non-Javadoc)
     * Plays the current scene.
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