package Scenes;

import Utils.*;
import Characters.Player;
public class PathTwo extends Scene{

    public PathTwo(){
        super("path 2", 2);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        System.out.println(super.getDescription());
    }
}