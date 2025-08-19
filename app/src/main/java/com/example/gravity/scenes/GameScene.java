package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.gravity.clases.GameManager;
import com.example.gravity.utilits.SettingsGame;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class GameScene extends SceneGame {

    enum GameState{
        READY, RUNNING, PAUSE, GAME_OVER
    }

    GameState gameState;

    GameManager gameManager;

    public GameScene(CoreGame coreFW) {
        super(coreFW);
        gameState = GameState.READY;
        gameManager = new GameManager(coreFW, sceneWidth, sceneHeight);
        if(SettingsGame.sMusicOn){
            ResourceGame.sMainMusicGame.play(true,0.5f);
        }
    }

    @Override
    public void update() {
        if(gameState==GameState.READY){
            updateStateReady();
        }
        if(gameState==GameState.RUNNING){
            updateStateRunning();
        }
        if(gameState==GameState.PAUSE){
            updateStatePause();
        }
        if(gameState==GameState.GAME_OVER){
            updateStateGameOver();
        }
    }


    @Override
    public void drawing() {
        graphicsFW.clearScene(Color.BLACK);
        if(gameState==GameState.READY){
            drawingStateReady();
        }
        if(gameState==GameState.RUNNING){
            drawingStateRunning();
        }
        if(gameState==GameState.PAUSE){
            drawingStatePause();
        }
        if(gameState==GameState.GAME_OVER){
            drawingStateGameOver();
        }
    }

    private void drawingStateGameOver() {
        graphicsFW.clearScene(Color.BLACK);
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_gameOver),
                250,300,Color.WHITE,60,null);

        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_restart),
                250,360,Color.WHITE,30,null);

        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_exit),
                250,420,Color.WHITE,30,null);

        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_distance)+":"+gameManager.getPassedDistance(),
                250,200,Color.WHITE,30,null);
    }
    private void updateStateGameOver() {
        SettingsGame.addDistance(gameManager.getPassedDistance());
        if(coreGame.getmTouchListenerFW().getTouchUp(250,360,100,35)){
            coreGame.setScene(new GameScene(coreGame));
        }

        if(coreGame.getmTouchListenerFW().getTouchUp(250,420,100,35)){
            coreGame.setScene(new MainMenuScene(coreGame));
        }
    }

    private void drawingStatePause() {
        coreGame.getmGraphicsFW().drawText("ПАУЗА",200,300,Color.GREEN,50,null);
    }
    private void updateStatePause() {
        if(coreGame.getmTouchListenerFW().getTouchUp(0, sceneHeight, sceneWidth,sceneHeight)){
            gameState = GameState.RUNNING;
        }
    }

    private void drawingStateRunning() {
        graphicsFW.clearScene(Color.BLACK);
        gameManager.drawing(graphicsFW);
    }
    private void updateStateRunning() {
        gameManager.update();
        if(GameManager.gameOver){
            gameState = GameState.GAME_OVER;
        }
        if(coreGame.isPressedKeyBack()){
            gameState = GameState.PAUSE;
            coreGame.setPressedKeyBack(false);
        }
    }

    private void drawingStateReady() {
        graphicsFW.clearScene(Color.BLACK);
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateReady_ready), 250, 300, Color.WHITE, 60, null);
    }
    private void updateStateReady() {
        if(coreGame.getmTouchListenerFW().getTouchUp(0, sceneHeight, sceneWidth, sceneHeight)){
            gameState=GameState.RUNNING;
        }
    }

    @Override
    public void pause() {
        ResourceGame.sMainMusicGame.stop();
    }

    @Override
    public void resume() {
        if(SettingsGame.sMusicOn){
            ResourceGame.sMainMusicGame.play(true,0.5f);
        }

    }

    @Override
    public void dispose() {

    }
}
