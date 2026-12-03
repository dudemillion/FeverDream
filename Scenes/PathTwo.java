package Scenes;

import java.util.Scanner;
import Utils.Scene;
import Utils.GameManager;

public class PathTwo extends Scene{

    public PathTwo(){
        super("path 2", 2);
    }

    @Override
    public void playScene(GameManager gameManager){
        System.out.println(super.getDescription());
    }
}