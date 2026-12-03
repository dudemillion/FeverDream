package Scenes;

import java.util.Scanner;
import Utils.Scene;
import Utils.GameManager;
import Utils.SaveManager;

public class PathTwo extends Scene{

    public PathTwo(){
        super("path 2", 2);
    }

    @Override
    public void playScene(GameManager gameManager, SaveManager saveManager){
        System.out.println(super.getDescription());
    }
}