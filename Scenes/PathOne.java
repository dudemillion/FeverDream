package Scenes;

import Utils.GameManager;
import Utils.SaveManager;
import Utils.Scene;

public class PathOne extends Scene {

    public PathOne(){
        super("path 1", 1);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        System.out.println(super.getDescription());
    }
}
