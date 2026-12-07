package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;

public class HomeDepotIntroScene extends Scene {

    public HomeDepotIntroScene() {
        super("Looking around, you recognize the place you have entered. From the towering aisles to the looming orange signs hanging from the rafters, this place could only be one dreadful superstore. Home Depot.", 3);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int reg = 50;
        int dialogue = 70;
        Helpers.typewrite(getDescription(), reg);
        Helpers.typewrite("In front of you stands somebody that may possibly be worse. For your Twitter PR, at least. Kanye West.", reg);
        Helpers.typewrite("Kanye West: \"Alas! Another has fallen upon this depot of homes! Make quick pace, my friend; my concert cannot wait another minute! Swiftly, obtain me paper mache, and you shall be rewarded greatly!\" (1: Accept | 2: Decline)", dialogue);
        Scanner input = gameManager.getInput();
        while (true) {
            try {
                int answerKanye = input.nextInt();
<<<<<<< HEAD
                if (answerKanye == 9){
                    saveManager.saveGame(gameManager.getCurrentSceneID());
=======
                if (answerKanye == 9) {
                    saveManager.saveGame(getSceneId());
                    break;
>>>>>>> 4d774f86f28fcf972a313d7ed651f44edb003a09
                }
                if (answerKanye > 2 || answerKanye < 1) {
                    throw new Exception();
                }
                if (answerKanye == 2) {
                    Helpers.typewrite("Kanye West stares at you for a minute, before another Kanye West appears from the aisles.", dialogue);
                    Helpers.typewrite("Kanye West: \"Alas! Another has fallen upon this depot of homes! Make quick pace, my friend; my concert cannot wait another minute! Swiftly, obtain me paper mache, and you shall be rewarded greatly!\" (1: Accept | 2: Decline)", dialogue);
                }
                else if (answerKanye == 1) {
                    break;
                }
            } catch (Exception e) {
                Helpers.typewrite("Kanye West: \"What was that? Speak up! If you are quiet, then who shall hear your voice!\"", dialogue);
                input.reset();
            }
        }
        gameManager.setCurrentSceneID(4);
        gameManager.displayScene();
    }
}
