package Scenes;

import java.util.Scanner;
import Utils.Scene;
import Utils.GameManager;

public class PathOne extends Scene{

    public PathOne(){
        super("path 1", 1);
    }

    @Override
    public void playScene(GameManager gameManager){
        System.out.println(super.getDescription());
    }
}