package Scenes;

import Characters.Player;
import Utils.*;
/**
 * The McDonalds scene.
 */
public class McDonalds extends Scene {

    /**
     * Sets the initial description of the scene.
     */
    public McDonalds(){
        super("You suddenly find yourself in your grandma’s old house.", 5);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        int dialogue = 70;
        int reg = 50;
        Helpers.typewrite(super.getDescription(), reg);
        Helpers.typewrite("Grandma: \"Is that my grandchild? Why, hello, grandchild. Say, wouldn't you get a 3.14159265 piece nugget meal from McDonald's for your grams?\"", dialogue);
        Helpers.typewrite("Being the grandchild you are, you have no option but to accept. Upon walking out of the house, you are instantly inside of the McDonald's. Inside, the line goes all the way out of the door. Not trying to wait for all that, you cut in line. No one in the line seems to mind, surprisingly. Eventually you reach the front of the line, where the cashier (who looks quite a bit like Splinter Master (the rat from earlier)) awaits your order.", reg);
        Helpers.typewrite("(Not) Splinter Master: \"Hey welcome to McDonald's, what can I get ya.\"", dialogue);
        Helpers.typewrite(player.getName() + ": \"Aren't you Splinter Master? Didn't we already meet?\"", dialogue);
        Helpers.typewrite("(Not) Splinter Master: \"No.\"", dialogue);
        Helpers.typewrite("You don't interrogate further.", reg);
        Helpers.typewrite(player.getName() + ": \"Can I have the 3.14159265 piece nugget meal?\"", dialogue);
        Helpers.typewrite("(Not) Splinter Master: \"The π piece or the 3.14159265 piece meal?\"", dialogue);
        Helpers.typewrite(player.getName() + ": \"3.14159265 piece, please.\"", dialogue);
        Helpers.typewrite("(Not) Splinter Master walks into the back and brings out a bag. He promptly hands it to you, and you walk out the door, never paying.", reg);
        Helpers.typewrite("You hand it to your grandma. She takes out the nugget box and opens it, and something about that extra .14159265 nugget calls to you. So you eat the whole meal while she is actively unboxing it.", reg);
        Helpers.typewrite("Grandma: \"You ate it! You rat! You mutt! You scoundrel!\"", dialogue);
        Helpers.typewrite("Grandma hits you on the side of the head with the cardboard box leftover from the nuggets. Somehow, despite the box being cardboard, it knocks you out.", reg);
        gameManager.setCurrentSceneID(10);
        gameManager.displayScene();
    }

}