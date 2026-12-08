package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;

/**
 * Hoshpital scene.
 */
public class Hoshpital extends Scene{

    /**
     * Sets the initial description of the scene.
     */
    public Hoshpital(){
        super("You wake up in a hospital bed. As you look around, you see a sign over the door out of your hospital room labeled \"Hoshpital\". You climb out of bed feeling well rested, healing you 10 HP, but taxes and medical bills take 10 HP, so you effectively healed 0 HP", 6);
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
        Helpers.typewrite("You swing your legs out the hospital bed onto the cold tiling of the hospital. Walking out of your hospital room, you realize you are behind the hospital receptionist desk. You assume the job can’t be too hard, so you take a seat and wait.", reg);
        Helpers.typewrite("A man with a fish stapled to the side of his face walks in.", reg);
        Helpers.typewrite("Fish-Face: \"Hey, I have a major headache. You think I should take anything?\"", dialogue);
        Helpers.typewrite("You stare at the fish for a while before looking behind the desk. You have a staple remover and an ibuprofen bottle. Which do you give him? (1: Staple Remover | 2: Ibuprofen)", reg);
        Scanner input = gameManager.getInput();
        boolean reset = true;
        while (reset) { 
            switch (Helpers.tryChoice(input)) {
                case 1 -> {Helpers.typewrite("You take the staple remover and reach up to the fish. You remove the staple, and the fish falls to the ground. The man stares at the fish and frowns. He leaves the hospital depressed. You saved him, but at what cost?", reg); reset = false;}
                
                case 2 -> {player.takeDamage(10); Helpers.typewrite("He smiles as you hand him the ibuprofen. He takes a pill and instantly drops dead. You should've known the fish was allergic to ibuprofen. Due to guilt, you take 10 damage. You now have " + player.getHP() + " HP. A broom comes by and sweeps the body away", reg); reset = false;}

                case 9 -> {reset = false; saveManager.saveGame(gameManager.getCurrentSceneID());}

                default -> {System.out.println("Please enter a valid answer."); input.reset();}
            }
        }
        reset = true;
        Helpers.typewrite("After him, a woman with a papercut on her index finger walks in.", reg);
        Helpers.typewrite("Woman: \"Can I get a bandaid for this?\"", dialogue);
        Helpers.typewrite("You look behind your desk. You have a bottle of hand sanitizer (extra alcohol edition) and a bandaid. Which do you give her? (1: Hand Sanitizer (extra alcohol edition) | 2: Bandaid)", reg);
        while (reset) {
            switch (Helpers.tryChoice(input)) {
                case 1 -> {Helpers.typewrite("You pull out the hand sanitizer and pump a bit on the wound. She holds her hand and yelps as the alcohol burns her. Slowly, though, she calms down as the wound closes. She walks out glaring at you, but you did end up saving her", reg); reset = false;}

                case 2 -> {player.takeDamage(10); Helpers.typewrite("You pull out the bandaid and as you put it on, you notice a singular germ on the bandaid. It is too late, though, as she has already left. You give her maybe a week before she drops. Because of guilt, you take 10 damage, leaving you with " + player.getHP() + " HP", reg); reset = false;}

                case 9 -> {reset = false; saveManager.saveGame(gameManager.getCurrentSceneID());}

                default -> {System.out.println("Please enter a valid answer."); input.reset();}
            }
        }
        reset = true;
        Helpers.typewrite("After her, another man walks into the hospital. His eyes are rolled back, and he's bleeding from the head, so you can assume he's unconscious. Except, he's walking perfectly fine. Also, he's bald.", reg);
        Helpers.typewrite("Bleeding Bald Man: \"Hey. I'm perfectly fine. Just want to check the place out.\"", dialogue);
        Helpers.typewrite("You look behind the desk and see a bandaid and… nothing else. Do you put the bandaid on his head? (1: Bandaid | 2: Let him be)", reg);
        while (reset) {
            switch (Helpers.tryChoice(input)) {
                case 1 -> {Helpers.typewrite("You place the bandaid on his head. He touches it, then shrugs", reg); Helpers.typewrite("Bleeding Bald Man: \"Thanks for the bandaid, I guess.\"", dialogue); Helpers.typewrite("He walks out the building.", reg); reset = false;}

                case 2 -> {player.takeDamage(10); Helpers.typewrite("You do nothing. You enter a tense staring contest with him. He wins, so you take 10 damage, leaving you with " + player.getHP() + " HP. He laughs at you as he leaves", reg); reset = false;}

                case 9 -> {reset = false; saveManager.saveGame(gameManager.getCurrentSceneID());}

                default -> {System.out.println("Please enter a valid answer."); input.reset();}
        }
        }
        
        Helpers.typewrite("No more customers come in after him, so you pull out your phone. For some reason, every single app on your phone is the White Castle app. You decide to open one in hopes of it being anything but White Castle.", reg);
        gameManager.setCurrentSceneID(7);
        gameManager.displayScene();
    }
}