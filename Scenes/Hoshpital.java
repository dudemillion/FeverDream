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
        Scanner input = new Scanner(System.in);
        boolean reset = true;
        while (reset) { 
            switch (Helpers.tryChoice(input)) {
                case 1 -> {Helpers.typewrite("You take the staple remover and reach up to the fish. You remove the staple, and the fish falls to the ground. The man stares at the fish and frowns. He leaves the hospital depressed. You saved him, but at what cost?", reg); reset = false;}
                
                case 2 -> {player.takeDamage(10); Helpers.typewrite("He smiles as you hand him the ibuprofen. He takes a pill and instantly drops dead. You should've known the fish was allergic to ibuprofen. Due to guilt, you take 10 damage. You now have " + player.getHP() + " HP. A broom comes by and sweeps the body away", reg); reset = false;}

                case 9 -> {reset = false; saveManager.saveGame(gameManager.getCurrentSceneID());}

                default -> {System.out.println("Please enter a valid answer."); input.reset();}
            }
        }
    }
}