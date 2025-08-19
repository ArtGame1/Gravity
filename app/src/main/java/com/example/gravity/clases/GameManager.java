package com.example.gravity.clases;

import com.example.gravity.generators.GeneratorBackground;
import com.example.gravity.generators.GeneratorEnemy;
import com.example.gravity.generators.GeneratorGifts;
import com.example.gravity.objects.HUD;
import com.example.gravity.objects.MainPlayer;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CollisionDetect;
import com.example.my_framework.CoreGame;
import com.example.my_framework.GraphicsGame;

public class GameManager {
    //RegionFields
    public final static double SPEED_ANIMATION = 3;
    private int mMaxScreenY;
    private int mMaxScreenX;
    private int mMinScreenY;
    private int mPassedDistance;
    private int mCurrentSpeedPlayer;
    private int mCurrentShieldsPlayer;
    public static boolean gameOver;
    private MainPlayer mMainPlayer;
    private GeneratorBackground mGeneratorBackground;
    private GeneratorEnemy mGeneratorEnemy;
    private GeneratorGifts mGeneratorGifts;
    private HUD mHud;
    //endregion

    public GameManager(CoreGame coreFW, int sceneWidth, int sceneHeight){
        init(coreFW, sceneWidth, sceneHeight);
    }

    private void init(CoreGame coreFW, int sceneWidth, int sceneHeight) {
        mHud = new HUD(coreFW);
        int mMaxScreenX = sceneWidth;
        int mMaxScreenY = sceneHeight;
        int mMinScreenY = mHud.getHEIGHT_HUD();
        mMainPlayer = new MainPlayer(coreFW, mMaxScreenX, mMaxScreenY, mMinScreenY);
        mGeneratorBackground = new GeneratorBackground(sceneWidth, sceneHeight, mMinScreenY);
        mGeneratorGifts = new GeneratorGifts(sceneWidth, sceneHeight, mMinScreenY);
        mGeneratorEnemy = new GeneratorEnemy(sceneWidth, sceneHeight, mMinScreenY);
        gameOver = false;
    }

    public void update(){
        mGeneratorBackground.update(mMainPlayer.getSpeedPlayer());
        mMainPlayer.update();
        mGeneratorEnemy.update(mMainPlayer.getSpeedPlayer());
        mGeneratorGifts.update(mMainPlayer.getSpeedPlayer());
        mPassedDistance+=mMainPlayer.getSpeedPlayer();
        mCurrentSpeedPlayer = (int)mMainPlayer.getSpeedPlayer()*60;
        mCurrentShieldsPlayer = mMainPlayer.getShieldsPlayer();
        mHud.update(mPassedDistance,mCurrentSpeedPlayer,mCurrentShieldsPlayer);
        checkHit();
    }

    private void checkHit(){
        for(int i = 0; i < mGeneratorEnemy.enemyArrayList.size(); i++){
            if(CollisionDetect.collisionDetect(mMainPlayer, mGeneratorEnemy.enemyArrayList.get(i))){
                ResourceGame.sSoundHit.play(1);
                mMainPlayer.hitEnemy();
                mGeneratorEnemy.hitPlayer(mGeneratorEnemy.enemyArrayList.get(i));
            }
        }
        if(CollisionDetect.collisionDetect(mMainPlayer, mGeneratorGifts.getmProtector())){
            hitPlayerWithProtector();
        }
    }

    private void hitPlayerWithProtector() {
        mMainPlayer.hitProtector();
        mGeneratorGifts.hitProtectorWithPlayer();
    }

    public void drawing(GraphicsGame graphicsFW){
        mMainPlayer.drawing(graphicsFW);
        mGeneratorBackground.drawing(graphicsFW);
        mGeneratorGifts.drawing(graphicsFW);
        mGeneratorEnemy.drawing(graphicsFW);
        mHud.drawing(graphicsFW);
    }

    public int getPassedDistance() {
        return mPassedDistance;
    }
}
