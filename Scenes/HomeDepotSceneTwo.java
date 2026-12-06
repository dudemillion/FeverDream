package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;

public class HomeDepotSceneTwo extends Scene {
    
    public HomeDepotSceneTwo() {
        super("Having no choice but to do as Kanye says, you venture on into the aisles of the Home Depot. You look down the aisles, yet every item is everything but paper. Cherrywood firewood, wood shavings bagged like potato chips, a 0.00001 volt lightbulb, a fishing pole shaped like the fibonacci sequence. Finally, you find it. The perfect paper. But standing in front of it is Kanye... but not quite Kanye...", 4);
    }

    @Override 
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int reg = 50;
        int dialogue = 70;
        Scanner input = new Scanner(System.in);
        Helpers.typewrite(getDescription(), reg);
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