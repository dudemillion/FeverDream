package Scenes;

import Utils.*;
import Characters.Player;
public class PathOne extends Scene {

    public PathOne(){
        super("path 1", 1);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager, Player player){
        System.out.println(super.getDescription());
    }
}
