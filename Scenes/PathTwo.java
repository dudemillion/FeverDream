package Scenes;

import Utils.*;

public class PathTwo extends Scene{

    public PathTwo(){
        super("path 2", 2);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        System.out.println(super.getDescription());
    }
}