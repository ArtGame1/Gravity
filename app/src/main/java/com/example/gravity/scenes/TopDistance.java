package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.gravity.utilits.SettingsGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class TopDistance extends SceneGame {

    private String[] mNumbers = new String[5]; //Массив для хранения 5 лучших результатов

    public TopDistance(CoreGame coreFW) {
        super(coreFW); //Вызов конструктора родительского класса

        //Заполняем массив строками с номерами мест и рекордами из настроек
        for(int i = 0; i < 5; i++){
            this.mNumbers[i] = " " + (i + 1) + "." + SettingsGame.mDistance[i];
        }
    }

    @Override
    public void update() {
        //Касание в любом месте экрана - возврат в главное меню
        if(coreGame.getmTouchListenerFW().getTouchUp(0, sceneHeight, sceneWidth, sceneHeight)){
            coreGame.setScene(new MainMenuScene(coreGame));
        }
    }

    @Override
    public void drawing() {
        //Заголовок "ТАБЛИЦА РЕКОРДОВ"
        graphicsFW.drawText(coreGame.getString(R.string.txt_top_distance), 120, 200, Color.WHITE, 40, null);

        //Отображение 5 лучших результатов
        graphicsFW.drawText(String.valueOf(mNumbers[0]), 120, 250, Color.GREEN, 35, null); // 1 место
        graphicsFW.drawText(String.valueOf(mNumbers[1]), 120, 300, Color.GREEN, 35, null); // 2 место
        graphicsFW.drawText(String.valueOf(mNumbers[2]), 120, 350, Color.GREEN, 35, null); // 3 место
        graphicsFW.drawText(String.valueOf(mNumbers[3]), 120, 400, Color.GREEN, 35, null); // 4 место
        graphicsFW.drawText(String.valueOf(mNumbers[4]), 120, 450, Color.GREEN, 35, null); // 5 место
    }

    @Override
    public void pause() {
        //Приостановка сцены (не используется)
    }

    @Override
    public void resume() {
        graphicsFW.clearScene(Color.BLACK); //Очищаем экран при возобновлении
    }

    @Override
    public void dispose() {
        //Освобождение ресурсов (не используется)
    }
}