package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.utilits.ResourceGame;
import com.example.gravity.utilits.SettingsGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class SettingsScene extends SceneGame {

    SettingsScene(CoreGame coreGame) {
        super(coreGame); //Вызов конструктора родительского класса
    }

    @Override
    public void update() {
        //Нажатие кнопки "Назад" - возврат в главное меню
        if(coreGame.isPressedKeyBack()){
            coreGame.setPressedKeyBack(false); //Сбрасываем флаг нажатия
            coreGame.setScene(new MainMenuScene(coreGame)); //Переход в главное меню
        }

        //Кнопка переключения звука (координаты: x=400-500, y=350-380)
        if(coreGame.getmTouchListenerFW().getTouchUp(400, 350, 100, 30)){
            SettingsGame.sSoundOn = !SettingsGame.sSoundOn; //Переключаем звук
            SettingsGame.saveSettings(coreGame); //Сохраняем настройки
        }

        //Кнопка переключения музыки (координаты: x=400-500, y=300-330)
        if(coreGame.getmTouchListenerFW().getTouchUp(400, 300, 100, 30)){
            SettingsGame.sMusicOn = !SettingsGame.sMusicOn; //Переключаем музыку
            SettingsGame.saveSettings(coreGame); //Сохраняем настройки
        }
    }

    @Override
    public void drawing() {
        coreGame.getmGraphicsFW().clearScene(Color.BLACK); //Очистка экрана черным цветом

        //Заголовок экрана настроек
        coreGame.getmGraphicsFW().drawText("Настройки",
                250, 200, Color.GREEN, 40, null);

        //Текст "Музыка"
        coreGame.getmGraphicsFW().drawText("Музыка",
                250, 300, Color.GREEN, 30, null);

        //Текст "Звук"
        coreGame.getmGraphicsFW().drawText("Звук",
                250, 350, Color.GREEN, 30, null);

        //Отображение состояния музыки (Включено/Выключено)
        if(SettingsGame.sMusicOn){
            coreGame.getmGraphicsFW().drawText("Включено",
                    400, 300, Color.GREEN, 30, null);
        } else {
            coreGame.getmGraphicsFW().drawText("Выключено",
                    400, 300, Color.RED, 30, null);
        }

        //Отображение состояния звука (Включено/Выключено)
        if(SettingsGame.sSoundOn){
            coreGame.getmGraphicsFW().drawText("Включено",
                    400, 350, Color.GREEN, 30, null);
        } else {
            coreGame.getmGraphicsFW().drawText("Выключено",
                    400, 350, Color.RED, 30, null);
        }
    }

    @Override
    public void pause() {
        //Приостановка сцены (не используется)
    }

    @Override
    public void resume() {
        //Возобновление сцены (не используется)
    }

    @Override
    public void dispose() {
        //Освобождение ресурсов (не используется)
    }
}