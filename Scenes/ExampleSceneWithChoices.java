package Scenes;

import Utils.*;
import java.util.Scanner;
import Characters.Player;

public class ExampleSceneWithChoices extends Scene{
    
    public ExampleSceneWithChoices(){
        super("test Two", 1);
        super.addChoice("path 12");
        super.addChoice("path 22");
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        Scanner input = new Scanner(System.in); 
        System.out.println(super.getDescription());
        for (String choice : super.getChoices()){
            System.out.println(choice);
        }
        // just an example if you have a more efficient way please change it.
        boolean reset = true;
        while (reset) {
            switch (input.nextInt()) {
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
        input.close();
    }
}