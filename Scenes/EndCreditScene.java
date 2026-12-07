package Scenes;

import Characters.Player;
import Utils.*;

public class EndCreditScene extends Scene{
    
    public EndCreditScene(){
        super("THE END.\nCredits:\nKanye West\nSerena Rogers\nNikhil Bhalla\nIniya Rathinakumar\nNicholas Foles\nAnd you. Thank you.", 10);
    }

    @Override 
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player) {
        int reg = 50;
        Helpers.typewrite(getDescription(), reg);
    }
}