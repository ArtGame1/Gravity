package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class ExitScene extends SceneGame {

    public ExitScene(CoreGame coreGame) {
        super(coreGame); //Вызов конструктора родительского класса
    }

    @Override
    public void update() {
        //Проверка касания кнопки "ДА" (координаты: x=150-250, y=100-135)
        if(coreGame.getmTouchListenerFW().getTouchUp(150, 250, 100, 35)){
            coreGame.finish(); // Закрытие приложения
        }

        //Проверка касания кнопки "НЕТ" (координаты: x=150-250, y=300-335)
        if(coreGame.getmTouchListenerFW().getTouchUp(150, 300, 100, 35)){
            coreGame.setScene(new MainMenuScene(coreGame)); //Возврат в главное меню
        }
    }

    @Override
    public void drawing() {
        coreGame.getmGraphicsFW().clearScene(Color.BLACK); //Очистка экрана черным цветом

        //Заголовок с вопросом
        coreGame.getmGraphicsFW().drawText("Вы точно хотите выйти?", 150, 200,
                Color.GREEN, 50, ResourceGame.mainMenuFont);

        //Кнопка "ДА"
        coreGame.getmGraphicsFW().drawText("ДА", 150, 250,
                Color.GREEN, 35, ResourceGame.mainMenuFont);

        //Кнопка "НЕТ"
        coreGame.getmGraphicsFW().drawText("НЕТ", 150, 300,
                Color.GREEN, 35, ResourceGame.mainMenuFont);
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