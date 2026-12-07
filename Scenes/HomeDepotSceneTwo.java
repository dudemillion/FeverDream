package Scenes;

import Characters.Player;
import Utils.*;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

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
        Helpers.typewrite("You watch as the paper flies towards you, malicious intent written all over its face. Like, actually, the words \"malicious intent\" was scribbled all on it. Suddenly, the paper stops just short of your stomach. It holds out a paper-y fist—an obvious challenge in a duel of rock paper scissors. You hold out your fist, ready to meet it in battle.", reg);
        int roundCount = 0;
        // i forgot the random logic we wanted for this so i made it fully random besides the first two rounds. he throws rock there
        while (true) {
            roundCount++;
            System.out.println("Rock, paper, scissors...! (1(Rock), 2(Paper), 3(Scissors))");
            String rock = "You keep your fist balled.";
            String paper = "You flatten your hand, signaling paper.";
            String scissors = "You split your pointer finger and middle finger, showing scissors.";
            String kanyeRock = "The paper hand stays as a fist, signaling rock.";
            String kanyePaper = "The paper hand, as expected, spread its fingers and threw paper.";
            String kanyeScissors = "The paper hand splits its middle and index finger, throwing scissors.";
            int choice = Helpers.tryChoice(input);
            int kanyeChoice = ThreadLocalRandom.current().nextInt(1, 4);
            int damage = ThreadLocalRandom.current().nextInt(5, 21);
            if (roundCount == 1 || roundCount == 2) {
                kanyeChoice = 1;
            }
            if (choice == 1) {
                Helpers.typewrite(rock, reg);
                if (kanyeChoice == 1) {
                    Helpers.typewrite(kanyeRock + " A tie?! Play again!", reg);
                } else if (kanyeChoice == 2) {
                    player.takeDamage(damage);
                    Helpers.typewrite(kanyePaper + " Kanye East laughs as he covers your fist. You've taken " + damage + " damage and you now have " + player.getHP() + " HP. But you do not accept defeat as the ending! You challenge again!", reg);
                } else {
                    Helpers.typewrite(kanyeScissors + " You crush the paper hand as Kanye East fades away, defeated by who he once called a fool. You've obtained paper mache!", reg);
                    break;
                }
            } else if (choice == 2) {
                Helpers.typewrite(paper, reg);
                if (kanyeChoice == 1) {
                    Helpers.typewrite(kanyeRock + " You cover the paper fist as Kanye East fades away, defeated by who he once called a fool. You've obtained paper mache!", reg);
                    break;
                } else if (kanyeChoice == 2) {
                    Helpers.typewrite(kanyePaper + " A tie?! Play again!", reg);
                } else {
                    player.takeDamage(damage);
                    Helpers.typewrite(kanyeScissors + " Kanye East maniacally laughs as he gives you a paper cut with the scissors. You've taken " + damage + " damage and you now have " + player.getHP() + " HP. But you do not accept defeat as the ending! You challenge again!", reg);
                }
            } else if (choice == 3) {
                Helpers.typewrite(scissors, reg);
                if (kanyeChoice == 1) {
                    player.takeDamage(damage);
                    Helpers.typewrite(kanyeRock + " The paper hand stays as a fist, showing rock. Kanye East laughs as the paper hand crushes your hand. You've taken " + damage + " damage and you now have " + player.getHP() + " HP. But you do not accept defeat as the ending! You challenge again!", reg);
                } else if (kanyeChoice == 2) {
                    Helpers.typewrite(kanyePaper + "You cut the paper hand, rendering it useless. Kanye East fades away, defeated by who he once called a fool. You've obtained paper mache!", reg);
                    break;
                } else {
                    Helpers.typewrite(kanyeScissors + "A tie?! Player again!", reg);
                }
            }
        }  
    }
}