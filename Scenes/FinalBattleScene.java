package Scenes;

import Characters.Player;
import Characters.Boss;
import Utils.*;
import java.util.Scanner;

/**
 * Chess scene.
 */
public class FinalBattleScene extends Scene{

    /**
     * Sets the initial description of the scene.
     */
    public FinalBattleScene () { 
        super("You eventually walk out of the auditorium, and find yourself in front of a city limits sign that says \"Wyoming, Michigan\". Waiting on the other side of the sign is Kanye East", 9);
    }

    /**    (non-Javadoc)
     * Plays the scene.
     * @see Utils.Scene#playScene(Utils.GameManager, Utils.SaveManager, Characters.Player)
     */
    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        Boss KanyeBot = new Boss(500);
        int reg = 50;
        int dialogue = 70;
        int battle = 20;
        Helpers.typewrite(super.getDescription(), reg);
        Helpers.typewrite("Kanye East: \"You've beaten everyone. The paper. The chess opponent. The white castle customer. But they aren't done. You're not done. This may be your fever dream…\"", dialogue);
        Helpers.typewrite("Behind Kanye East, your grandma, your chess opponent, the white castle customer, and fish-face all step out.", reg);
        Helpers.typewrite("Kanye East: \"...but this isn't your reality. Fever Team, assemble!\"", dialogue);
        Helpers.typewrite("You watch as they all conjoin limbs before a giant robot falls from the heavens. It has Kanye East's face, the chess opponent's left arm, your grandma's right arm, the White Castle customer's left leg, and fish-face's right leg. This is it. The final battle. Give it your all.", reg);
        Helpers.typewrite("BATTLE START", 100);
        Scanner input = gameManager.getInput();
        boolean battleContinue = true;
        int playerDamageDealt;
        double damageMultiplier = 1;
        int playerWin = 0;
        while (battleContinue) {
            Helpers.typewrite("Your HP: " + player.getHP() + " K4ny3-B0t HP: " +  KanyeBot.getHP() + "\n1: Attack\n2: Item\n3: Action", battle);
            boolean reset = true;
            while (reset) {
                playerDamageDealt = (int)((20 + (11 * Math.random())) * damageMultiplier);
                switch (Helpers.tryChoice(input)) {
                    case 1 -> {Helpers.typewrite("You recklessly charge forward and throw a punch. It weakly lands, but the impact frames deal " + playerDamageDealt + ".", reg); KanyeBot.hp -= playerDamageDealt; reset = false;}

                    case 2 -> {Helpers.typewrite("You open your backpack and find a bagel from your local K-Mart. You eat it in a single bite, healing " + playerDamageDealt + ".", reg); player.heal(playerDamageDealt); reset = false;}

                    case 3 -> {damageMultiplier *= 1.2; Helpers.typewrite("You pull out a boombox and play 2000s white girl music. Your attack is boosted by 20%.", reg); reset = false;}

                    case 9 -> {saveManager.saveGame(gameManager.getCurrentSceneID()); break;}

                    default -> {System.out.println("Please enter a valid answer."); input.reset();}
                }
            }

            if (KanyeBot.getHP() <= 0) {
                playerWin = 1;
                break;
            }

            int enemyAttack = KanyeBot.attack();
            Helpers.typewrite("K4ny3-B0t swings at you, dealing " + enemyAttack + " damage", dialogue);
            player.takeDamage(enemyAttack);

            if (player.getHP() > 0) {
                Helpers.typewrite("But you stand your ground.", dialogue);
            } else if (player.getHP() > -50) {
                Helpers.typewrite("But you hold your ground. You can't die now. Your attack is boosted by 10%.", dialogue);
                damageMultiplier *= 1.1;
            } else {
                playerWin = 2;
                battleContinue = false;
            }
        }
        if (playerWin == 1) {
            Helpers.typewrite("You stand on top of the mech. You've won. Kanye East crawls from the head, bleeding.", reg);
            Helpers.typewrite("Kanye East: \"Heh… not bad kid. Not bad at all. This is my last moments, but not yours, so remember kid, if you admire somebody you should go on 'head tell 'em… people never get the flowers while they can still smell 'em\"", dialogue);
            Helpers.typewrite("Kanye East fades away as your vision begins to fade.", reg);
            Helpers.typewrite("You wake up and glance around. It's your room again, but this time it's real. You look at your hands and consider. Maybe this truly was… our fever dream.", reg);
        } else {
            Helpers.typewrite("You fall to the ground. You can hear Kanye East's laugh from inside the mech.", reg);
            Helpers.typewrite("Kanye East: \"You had an extra 50 HP to work with, and you still lost! Ha!\"", dialogue);
            Helpers.typewrite("Your vision fades...", reg);
            Helpers.typewrite("You wake up in a sweat. You look around. It's your room again, but… you're real again. Weird dream. You go back to sleep.", reg);
        }
        gameManager.setCurrentSceneID(10);
        gameManager.displayScene();
    }
}