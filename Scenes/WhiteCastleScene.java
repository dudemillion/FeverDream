package Scenes;

import Characters.Player;
import Utils.*;
/**
 * The McDonalds scene.
 */
public class WhiteCastleScene extends Scene {

    /**
     * Sets the initial description of the scene.
     */
    public WhiteCastleScene(){
        super("You suddenly find yourself in a White Castle behind the counter. Your clothes have also magically become the White Castle work uniform. It is, however, a size too large for you, so you look a little stupid. In front of you, an old man impatiently waits for you.", 7);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int dialogue = 70;
        int reg = 50;
        Helpers.typewrite(super.getDescription(), reg);
    }
}