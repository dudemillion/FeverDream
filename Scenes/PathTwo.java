package Scenes;

import Utils.GameManager;
import Utils.SaveManager;
import Utils.Scene;

public class PathTwo extends Scene{

    public PathTwo(){
        super("path 2", 2);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        System.out.println(super.getDescription());
    }
}