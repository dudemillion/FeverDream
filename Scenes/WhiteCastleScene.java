package Scenes;

import Characters.Player;
import Utils.*;
/**
 * The White Castle scene.
 */
public class WhiteCastleScene extends Scene {

    /**
     * Sets the initial description of the scene.
     */
    public WhiteCastleScene(){
        super("You suddenly find yourself in a White Castle behind the counter. Your clothes have also magically become the White Castle work uniform. It is, however, a size too large for you, so you look a little stupid. In front of you, an old man impatiently waits for you.", 7);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int dialogue = 70;
        int reg = 50;
        Helpers.typewrite(super.getDescription(), reg);
        Helpers.typewrite("Old Man: \"You gonna take my order?\"", dialogue);
        Helpers.typewrite("You look down at the POS terminal. There's only one button and it says \"Fish Filet\". You press it. There's only one option for the sizes, and its the 2.71828 fish filet meal, not to be confused with the euler's number fish filet meal.", reg);
        Helpers.typewrite("You look up at the customer as you press the button. You see him instantly filled with rage as he looks at the price.", reg);
        Helpers.typewrite("Old Man: \"15 dollas?! I ain't paying 15 dollas!\"", dialogue);
        Helpers.typewrite("The old man promptly throws a right hook at you. Unfortunately for him, he's an 80 year old man, and you are not. You easily catch his fist, and return the favor to him with an uppercut. He gets launched out of the building through the roof. A suspiciously old-man-shaped hole is left in the roof.", reg);
        Helpers.typewrite("You turn around to see someone with a \"Hi! My name is Boss\" sticker sewn into his shirt. Appropriately, he is furious after seeing you annihilate a customer. He hits you with a sick combo that you can't even be mad at before knocking you out.", reg);
        gameManager.setCurrentSceneID(8);
        gameManager.displayScene();
    }
}