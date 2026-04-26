package com.example.gravity.scenes;

import android.graphics.Color;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class MainMenuScene extends SceneGame {

    public MainMenuScene(CoreGame coreFW) {
        super(coreFW); //Вызов конструктора родительского класса
    }

    @Override
    public void update() {
        //Кнопка "Новая игра" (координаты: x=20-120, y=300-350)
        if(coreGame.getmTouchListenerFW().getTouchUp(20, 300, 100, 50)){
            coreGame.setScene(new GameScene(coreGame)); //Переход на игровую сцену
            ResourceGame.sSoundTouch.play(1); //Звук нажатия
        }

        //Кнопка "Настройки" (координаты: x=20-120, y=350-400)
        if(coreGame.getmTouchListenerFW().getTouchUp(20, 350, 100, 50)){
            coreGame.setScene(new SettingsScene(coreGame)); //Переход на сцену настроек
            ResourceGame.sSoundTouch.play(1); //Звук нажатия
        }

        //Кнопка "Результаты" (координаты: x=20-120, y=400-450)
        if(coreGame.getmTouchListenerFW().getTouchUp(20, 400, 100, 50)){
            coreGame.setScene(new TopDistance(coreGame)); //Переход на сцену рекордов
            ResourceGame.sSoundTouch.play(1); //Звук нажатия
        }

        //Кнопка "Выход из игры" (координаты: x=20-120, y=450-500)
        if(coreGame.getmTouchListenerFW().getTouchUp(20, 450, 100, 50)){
            coreGame.setScene(new ExitScene(coreGame)); //Переход на сцену выхода
            ResourceGame.sSoundTouch.play(1); //Звук нажатия
        }
    }

    @Override
    public void drawing() {
        graphicsFW.clearScene(Color.BLACK); //Очистка экрана черным цветом

        //Заголовок игры
        graphicsFW.drawText("Гравитация", 100, 100, Color.BLUE, 60, ResourceGame.mainMenuFont);

        //Пункты меню
        graphicsFW.drawText("Новая игра", 20, 300, Color.BLUE, 40, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Настройки", 20, 350, Color.BLUE, 40, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Результаты", 20, 400, Color.BLUE, 40, ResourceGame.mainMenuFont);
        graphicsFW.drawText("Выход из игры", 20, 450, Color.BLUE, 40, ResourceGame.mainMenuFont);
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