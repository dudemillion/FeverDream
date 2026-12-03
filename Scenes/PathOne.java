package Scenes;

import Utils.GameManager;
import Utils.Scene;

public class PathOne extends Scene {

    public PathOne(){
        super("path 1", 1);
    }

    @Override
    public void playScene(GameManager gameManager){
        System.out.println(super.getDescription());
    }
}