package com.example.gravity.objects;

import android.graphics.Rect;

import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.AnimationGame;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.ObjectGame;
import com.example.my_framework.utilits.UtilRandomFW;

public class Enemy extends ObjectGame {

    private AnimationGame mAnimEnemy;

    public Enemy(int maxScreenX, int maxScreenY, int minScreenY, int enemyType) {
        init(maxScreenX, maxScreenY, minScreenY);
        initTypeEnemy(enemyType);
    }

    private void initTypeEnemy(int enemyType){
        switch (enemyType){
            case 1:
                speed=UtilRandomFW.getGap(1,6);
                mAnimEnemy = new AnimationGame(3,
                        ResourceGame.sSpriteEnemy.get(0),
                        ResourceGame.sSpriteEnemy.get(1),
                        ResourceGame.sSpriteEnemy.get(2),
                        ResourceGame.sSpriteEnemy.get(3));
                break;
            case 2:
                speed=UtilRandomFW.getGap(4,9);
                break;
        }
    }

    private void init(int maxScreenX, int maxScreenY, int minScreenY){
        this.maxScreenX = maxScreenX;
        this.maxScreenY = maxScreenY - ResourceGame.sSpriteEnemy.get(0).getHeight();
        this.minScreenY = minScreenY;
        this.minScreenX = 0;
        x = maxScreenX;
        y = UtilRandomFW.getGap(minScreenY, maxScreenY);
        radius = ResourceGame.sSpriteEnemy.get(0).getWidth()/4;
    }

    public void update(double speedPlayer){
        x-=speed;
        x-=speedPlayer;
        if(x<minScreenX){
            x = maxScreenX;
            y = UtilRandomFW.getGap(minScreenY, maxScreenY);
        }
        mAnimEnemy.runAnimation();
        hitBox = new Rect(x,y,
                ResourceGame.sSpriteEnemy.get(0).getWidth(),
                ResourceGame.sSpriteEnemy.get(0).getHeight());
    }

    public void drawing(GraphicsGame graphicsFW){
        mAnimEnemy.drawingAnimation(graphicsFW,x,y);
    }
}
