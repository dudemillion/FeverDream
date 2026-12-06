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
        Helpers.typewrite("In front of you stands somebody that may possibly be worse. For your Twitter PR, at least. Kanye West.", reg);
        Helpers.typewrite("Kanye West: \"Alas! Another has fallen upon this depot of homes! Make quick pace, my friend; my concert cannot wait another minute! Swiftly, obtain me paper mache, and you shall be rewarded greatly!\" (1: Accept | 2: Decline)", dialogue);
        Scanner input = new Scanner(System.in);
        while (true) {
            try {
                int answerKanye = input.nextInt();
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
                input.next();
            }
        }
        Helpers.typewrite("Having no choice but to do as Kanye says, you venture on into the aisles of the Home Depot. You look down the aisles, yet every item is everything but paper. Cherrywood firewood, wood shavings bagged like potato chips, a 0.00001 volt lightbulb, a fishing pole shaped like the fibonacci sequence. Finally, you find it. The perfect paper. But standing in front of it is Kanye... but not quite Kanye...", reg);
        Helpers.typewrite("Tremble, fool! For it is I, Kanye East, Kanye West's evil twin brother! Mwahahaha! You want this paper? Too bad! Go, my paper underling—annihlate this fool!", dialogue);
        Helpers.typewrite(getDescription(), dialogue);
        Helpers.typewrite("You watch as the paper flies towards you, malicious intent written all over its face. Like, actually, the words \"malicious intent\" was scribbled all on it. Suddenly, the paper stops just short of your stomach. It holds out a paper-y fist—an obvious challenge in a duel of rock paper scissors. You hold out your fist, ready to meet it in battle.", dialogue);
        boolean reset = true;
        while (reset) {
            switch (Helpers.tryChoice(input)) {
                case 1 -> {
                    reset = false;
                    gameManager.setCurrentSceneID(1);
                    gameManager.displayScene();
                }
                case 2 -> {
                    reset = false;
                    gameManager.setCurrentSceneID(2);
                    gameManager.displayScene();
                } case 9 -> {
                    reset = false;
                    saveManager.saveGame(gameManager.getCurrentSceneID());
                }
                default -> {
                    System.out.println("Invalid input, please enter one of the availible options");
                    input.reset();
                }
            }
        } 
    }
}
