package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.utilits.ResourceGame;
import com.example.gravity.utilits.SettingsGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class SettingsScene extends SceneGame {
    SettingsScene(CoreGame coreGame) {
        super(coreGame);
    }

    @Override
    public void update() {
        if (coreGame.isPressedKeyBack()){
            coreGame.setPressedKeyBack(false);
            coreGame.setScene(new MainMenuScene(coreGame));
        }

        if(coreGame.getmTouchListenerFW().getTouchUp(400,350,100,30)){
            SettingsGame.sSoundOn =!SettingsGame.sSoundOn;
            SettingsGame.saveSettings(coreGame);
        }
        if(coreGame.getmTouchListenerFW().getTouchUp(400,300,100,30)){
            SettingsGame.sMusicOn =!SettingsGame.sMusicOn;
            SettingsGame.saveSettings(coreGame);
        }
    }

    @Override
    public void drawing() {
        coreGame.getmGraphicsFW().clearScene(Color.BLACK);
        coreGame.getmGraphicsFW().drawText("Настройки",
                250,200,Color.GREEN,40,null);

        coreGame.getmGraphicsFW().drawText("Музыка",
                250,300,Color.GREEN,30,null);

        coreGame.getmGraphicsFW().drawText("Звук",
                250,350,Color.GREEN,30,null);



        if(SettingsGame.sMusicOn){
            coreGame.getmGraphicsFW().drawText("Включено",
                    400,300,Color.GREEN,30,null);
        } else coreGame.getmGraphicsFW().drawText("Выключено",
                400,300,Color.RED,30,null);

        if(SettingsGame.sSoundOn){
            coreGame.getmGraphicsFW().drawText("Включено",
                    400,350,Color.GREEN,30,null);
        } else coreGame.getmGraphicsFW().drawText("Выключено",
                400,350,Color.RED,30,null);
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
