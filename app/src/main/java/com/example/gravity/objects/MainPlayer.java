package com.example.gravity.objects;

import android.graphics.Rect;

import com.example.gravity.clases.GameManager;
import com.example.my_framework.AnimationGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.ObjectGame;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.utilits.UtilTimerDelay;

public class MainPlayer extends ObjectGame {
    final int GRAVITY = -3;
    final int MAX_SPEED = 15;
    final int MIN_SPEED = 1;
    AnimationGame animMainPlayer;
    AnimationGame animMainPlayerBoost;
    AnimationGame animExplosionPlayer;
    AnimationGame animPlayerShieldsOn;
    AnimationGame animPlayerShieldsOnBoost;
    CoreGame coreFW;
    UtilTimerDelay timerOnShieldHit;
    UtilTimerDelay timerOnGameOver;
    UtilTimerDelay timerShieldsOn;

    boolean boosting;
    private int shieldsPlayer;
    boolean hitEnemy;
    boolean isGameOver;
    static boolean shieldsOn;

    public MainPlayer(CoreGame coreFW, int maxScreenX, int maxScreenY, int minScreenY) {
        shieldsOn = false;
        x = 20;
        y = 200;
        speed = GameManager.SPEED_ANIMATION;
        shieldsPlayer = 100;
        boosting = false;
        hitEnemy = false;
        isGameOver = false;

        radius = ResourceGame.sSpritePlayer.get(0).getWidth()/4;

        timerOnShieldHit = new UtilTimerDelay();
        timerOnGameOver = new UtilTimerDelay();
        timerShieldsOn = new UtilTimerDelay();

        this.coreFW=coreFW;
        this.maxScreenX = maxScreenX;
        this.maxScreenY = maxScreenY - ResourceGame.sSpritePlayer.get(0).getHeight();
        this.minScreenY = minScreenY;
        initAnimation();
    }

    private void initAnimation() {
        animMainPlayer = new AnimationGame(speed, ResourceGame.sSpritePlayer.get(0),
                ResourceGame.sSpritePlayer.get(1),
                ResourceGame.sSpritePlayer.get(2),
                ResourceGame.sSpritePlayer.get(3));

        animMainPlayerBoost = new AnimationGame(speed, ResourceGame.sSpritePlayerBoost.get(0),
                ResourceGame.sSpritePlayerBoost.get(1),
                ResourceGame.sSpritePlayerBoost.get(2),
                ResourceGame.sSpritePlayerBoost.get(3));

        animExplosionPlayer = new AnimationGame(speed,
                ResourceGame.sSpriteExplosionPlayer.get(0),
                ResourceGame.sSpriteExplosionPlayer.get(1),
                ResourceGame.sSpriteExplosionPlayer.get(2),
                ResourceGame.sSpriteExplosionPlayer.get(3));

        animPlayerShieldsOn = new AnimationGame(speed,
                ResourceGame.sSpritePlayerShieldsOn.get(0),
                ResourceGame.sSpritePlayerShieldsOn.get(1),
                ResourceGame.sSpritePlayerShieldsOn.get(2),
                ResourceGame.sSpritePlayerShieldsOn.get(3));

        animPlayerShieldsOnBoost = new AnimationGame(speed,
                ResourceGame.sSpritePlayerShieldsOnBoost.get(0),
                ResourceGame.sSpritePlayerShieldsOnBoost.get(1),
                ResourceGame.sSpritePlayerShieldsOnBoost.get(2),
                ResourceGame.sSpritePlayerShieldsOnBoost.get(3));
    }

    public void update() {
        if(coreFW.getmTouchListenerFW().getTouchDown(0,maxScreenY,maxScreenX,maxScreenY)){
            startBoosting();
        }
        if(coreFW.getmTouchListenerFW().getTouchUp(0,maxScreenY,maxScreenX,maxScreenY)){
            stopBoosting();
        }

        updateBoosting();

        hitBox = new Rect(x,y,
                ResourceGame.sSpritePlayer.get(0).getWidth(),
                ResourceGame.sSpritePlayer.get(0).getHeight());

        if(isGameOver){
            animExplosionPlayer.runAnimation();
        }
    }

    private void updateBoosting(){
        if(boosting){
            speed+=0.1;
        } else speed-=3;
        if(speed>MAX_SPEED){
            speed=MAX_SPEED;
        }
        if(speed<MIN_SPEED){
            speed=MIN_SPEED;
        }


        y-=speed+GRAVITY;
        if(y<minScreenY){
            y=minScreenY;
        }
        if(y > maxScreenY){
            y = maxScreenY;
        }

        if (timerShieldsOn.timerDelay(5)){
            shieldsOn = false;
        }

        if(boosting){
            if(shieldsOn){
                animPlayerShieldsOnBoost.runAnimation();
            } else animMainPlayerBoost.runAnimation();
        } else if (shieldsOn) {
            animPlayerShieldsOn.runAnimation();
        } else animMainPlayer.runAnimation();
    }

    private void stopBoosting() {
        boosting = false;
    }

    private void startBoosting() {
        boosting = true;
    }

    public void drawing(GraphicsGame graphicsFW){
        if(!isGameOver){
            if(!hitEnemy){
                if(boosting){
                    if(shieldsOn){
                        animPlayerShieldsOnBoost.drawingAnimation(graphicsFW,x,y);
                    } else animMainPlayerBoost.drawingAnimation(graphicsFW,x,y);
                } else if (shieldsOn) {
                    animPlayerShieldsOn.drawingAnimation(graphicsFW,x,y);
                } else animMainPlayer.drawingAnimation(graphicsFW,x,y);
            } else {
                graphicsFW.drawTexture(ResourceGame.sShieldHitEnemy,x,y);
                hitEnemy = !timerOnShieldHit.timerDelay(0.2);
            }
        } else {
            animExplosionPlayer.drawingAnimation(graphicsFW,x,y);
            if(timerOnGameOver.timerDelay(0.5)){
                GameManager.gameOver = true;
            }
        }
    }

    public double getSpeedPlayer(){
        return speed;
    }

    public int getShieldsPlayer(){
        return shieldsPlayer;
    }

    public void hitEnemy(){
        if(!shieldsOn){
            shieldsPlayer--;
            if(shieldsPlayer<0){
                ResourceGame.sSoundExplode.play(1);
                isGameOver=true;
                timerOnGameOver.startTimer();
            }
            hitEnemy = true;
            timerOnShieldHit.startTimer();
        }
    }

    public static boolean isShieldsOn() {
        return shieldsOn;
    }

    public void hitProtector(){
        shieldsOn = true;
        timerShieldsOn.startTimer();
    }
}
