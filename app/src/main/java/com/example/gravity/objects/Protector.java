package com.example.gravity.objects;

import android.graphics.Rect;

import com.example.gravity.clases.GameManager;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.AnimationGame;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.ObjectGame;
import com.example.my_framework.utilits.UtilRandomFW;

public class Protector extends ObjectGame {
    private AnimationGame mAnimProtector;

    public Protector(int maxScreenX, int maxScreenY, int minScreenY) {
        this.maxScreenX = maxScreenX;
        this.maxScreenY = maxScreenY - ResourceGame.sSpriteProtector.get(0).getHeight();
        this.minScreenY = minScreenY;
        this.minScreenX = 0;
        x = maxScreenX;
        y = UtilRandomFW.getGap(minScreenY, maxScreenY);
        radius = ResourceGame.sSpriteProtector.get(0).getWidth() / 2;
        hitBox = new Rect(x,y,
                ResourceGame.sSpriteProtector.get(0).getWidth(),
                ResourceGame.sSpriteProtector.get(0).getHeight());

        mAnimProtector = new AnimationGame(GameManager.SPEED_ANIMATION,
                ResourceGame.sSpriteProtector.get(0),
                ResourceGame.sSpriteProtector.get(1),
                ResourceGame.sSpriteProtector.get(2),
                ResourceGame.sSpriteProtector.get(3));
    }

    public void update(double speedPlayer){
        x -= speed;
        x -= speedPlayer;
        if(x<minScreenX){
            y = UtilRandomFW.getGap(minScreenY, maxScreenY);
        }
        mAnimProtector.runAnimation();

        hitBox = new Rect(x,y,
                ResourceGame.sSpriteEnemy.get(0).getWidth(),
                ResourceGame.sSpriteEnemy.get(0).getHeight());
    }

    public void drawing(GraphicsGame graphicsFW){
        mAnimProtector.drawingAnimation(graphicsFW,x,y);
    }
}
