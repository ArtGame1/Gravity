package com.example.gravity.scenes;

import android.graphics.Color;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class MainMenuScene extends SceneGame {


    public MainMenuScene(CoreGame coreFW) {
        super(coreFW);
    }

    @Override
    public void update() {
        if(coreGame.getmTouchListenerFW()
                .getTouchUp(20, 300, 100, 50)){
            coreGame.setScene(new GameScene(coreGame));
            ResourceGame.sSoundTouch.play(1);
        }
        if(coreGame.getmTouchListenerFW()
                .getTouchUp(20, 400, 100, 50)){
            coreGame.setScene(new TopDistance(coreGame));
            ResourceGame.sSoundTouch.play(1);
        }

        if(coreGame.getmTouchListenerFW()
                .getTouchUp(20, 350, 100, 50)){
            coreGame.setScene(new SettingsScene(coreGame));
            ResourceGame.sSoundTouch.play(1);
        }



        if(coreGame.getmTouchListenerFW()
                .getTouchUp(20, 450, 100, 50)){
            coreGame.setScene(new ExitScene(coreGame));
            ResourceGame.sSoundTouch.play(1);
        }
    }

    @Override
    public void drawing() {
        graphicsFW.clearScene(Color.BLACK);
        graphicsFW.drawText("Гравитация", 100, 100, Color.BLUE, 60, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Новая игра", 20, 300, Color.BLUE, 40, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Настройки", 20, 350, Color.BLUE, 40, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Результаты", 20, 400, Color.BLUE, 40, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Выход из игры", 20, 450, Color.BLUE, 40, ResourceGame.mainMenuFont);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {

    }
}
