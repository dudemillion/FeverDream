package Scenes;

import Utils.*;

public class PathOne extends Scene {

    public PathOne(){
        super("path 1", 1);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        System.out.println(super.getDescription());
    }
}
