package com.example.my_framework;

import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;

import java.io.IOException;

public class AudioGame {

    AssetManager assetManager; //Менеджер ресурсов для доступа к аудиофайлам
    SoundPool soundPool;       //Звуковой пул для воспроизведения коротких звуков

    //Конструктор - принимает Activity для настройки аудио
    public AudioGame(Activity activity){
        activity.setVolumeControlStream(AudioManager.STREAM_MUSIC); //Управление громкостью музыки
        assetManager = activity.getAssets(); //Получаем менеджер ресурсов

        //Настройка аудиоатрибутов для игры
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)           //Использование: игра
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION) //Тип контента: звуковые эффекты
                .build();

        //Создаем SoundPool с заданными атрибутами
        soundPool = new SoundPool.Builder().setAudioAttributes(audioAttributes).build();
    }

    //Загрузка фоновой музыки
    public MusicGame newMusic(String fileName){
        try {
            AssetFileDescriptor assetFileDescriptor = assetManager.openFd(fileName); //Открываем файл
            return new MusicGame(assetFileDescriptor); //Возвращаем объект музыки
        } catch (IOException e) {
            throw new RuntimeException("Невозможно загрузить музыку"); //Ошибка при загрузке
        }
    }

    //Загрузка звукового эффекта
    public SoundGame newSound(String fileName){
        AssetFileDescriptor assetFileDescriptor = null;
        try {
            assetFileDescriptor = assetManager.openFd(fileName); //Открываем файл
        } catch (IOException e) {
            e.printStackTrace(); //Печатаем ошибку, если файл не найден
        }

        int sound = soundPool.load(assetFileDescriptor, 0); //Загружаем звук в SoundPool
        return new SoundGame(sound, soundPool); //Возвращаем объект звука
    }
}