package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class ExitScene extends SceneGame {
    public ExitScene(CoreGame coreGame) {
        super(coreGame);
    }

    @Override
    public void update() {
        if(coreGame.getmTouchListenerFW().getTouchUp(150,250,100,35)){
            coreGame.finish();
        }
        if(coreGame.getmTouchListenerFW().getTouchUp(150,300,100,35)){
            coreGame.setScene(new MainMenuScene(coreGame));
        }
    }

    @Override
    public void drawing() {
        coreGame.getmGraphicsFW().clearScene(Color.BLACK);
        coreGame.getmGraphicsFW().drawText("Вы точно хотите выйти?",150,200,
                Color.GREEN,50, ResourceGame.mainMenuFont);
        coreGame.getmGraphicsFW().drawText("ДА",150,250,
                Color.GREEN, 35,ResourceGame.mainMenuFont);
        coreGame.getmGraphicsFW().drawText("НЕТ",150,300,
                Color.GREEN, 35, ResourceGame.mainMenuFont);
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
