package com.example.gravity.generators;

import com.example.gravity.objects.Enemy;
import com.example.my_framework.GraphicsGame;

import java.util.ArrayList;

public class GeneratorEnemy {
    private int mMaxScreenY;
    private int maxScreenX;
    private int minScreenY;

    public ArrayList<Enemy> enemyArrayList;

    public GeneratorEnemy(int sceneWidth, int sceneHeight, int minScreenY) {
        this.maxScreenX = sceneWidth;
        this.mMaxScreenY = sceneHeight;
        this.minScreenY = minScreenY;
        enemyArrayList = new ArrayList<>();
    }

    public void update(double speedPlayer){
        if(enemyArrayList.size()<6){
            addEnemy(1
            );
        }

        for(int i = 0; i < enemyArrayList.size(); i++){
            enemyArrayList.get(i).update(speedPlayer);
        }
    }

    private void addEnemy(int amountEnemy) {
        for(int i = 0; i < amountEnemy; i++){
            enemyArrayList.add(new Enemy(maxScreenX, mMaxScreenY, minScreenY,1));
        }
    }

    public void drawing(GraphicsGame graphicsFW){
        for(int i = 0; i < enemyArrayList.size(); i++){
            enemyArrayList.get(i).drawing(graphicsFW);
        }
    }

    public void hitPlayer(Enemy enemy){
        for(int i = 0; i < enemyArrayList.size(); i++){
            enemyArrayList.remove(enemy);
        }
    }
}
