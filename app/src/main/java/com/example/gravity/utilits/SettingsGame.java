package com.example.gravity.utilits;

import android.content.SharedPreferences;

import com.example.my_framework.CoreGame;

public class SettingsGame {

    //Настройки звука и музыки (по умолчанию включены)
    public static boolean sMusicOn = true;
    public static boolean sSoundOn = true;

    //Массив для хранения 5 лучших результатов (временно заполнен тестовыми значениями)
    public static int[] mDistance = {9999, 5555, 4444, 3333, 1111};

    //Сохранение настроек в SharedPreferences
    public static void saveSettings(CoreGame coreGame){
        SharedPreferences.Editor editor = coreGame.getmSharedPreferences().edit();
        editor.clear(); //Очищаем старые данные

        //Сохраняем настройки звука
        editor.putBoolean("soundOn", sSoundOn);
        editor.putBoolean("musicOn", sMusicOn);

        //Сохраняем 5 лучших результатов
        for(int i = 0; i < 5; i++){
            editor.putInt("passedDistance" + i, mDistance[i]);
        }

        editor.apply(); //Применяем изменения асинхронно
    }

    //Загрузка настроек из SharedPreferences
    public static void loadSettings(CoreGame coreGame){
        //Загружаем настройки звука (если нет сохраненных, берем значения по умолчанию)
        sSoundOn = coreGame.getmSharedPreferences().getBoolean("soundOn", true);
        sMusicOn = coreGame.getmSharedPreferences().getBoolean("musicOn", true);

        //Загружаем 5 лучших результатов
        for(int i = 0; i < 5; i++){
            mDistance[i] = coreGame
                    .getmSharedPreferences()
                    .getInt("passedDistance" + i, mDistance[i]);
        }
    }

    //Добавление нового результата в таблицу рекордов
    public static void addDistance(int values){
        for(int i = 0; i < 5; i++){
            //Если новый результат больше текущего рекорда на позиции i
            if(mDistance[i] < values){
                mDistance[i] = values; //Заменяем рекорд
                break; //Выходим из цикла (добавили только один раз)
            }
        }
    }
}