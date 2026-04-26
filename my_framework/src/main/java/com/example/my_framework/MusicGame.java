package com.example.my_framework;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;

import java.io.IOException;

public class MusicGame implements MediaPlayer.OnCompletionListener {

    MediaPlayer mediaPlayer; // Объект MediaPlayer для воспроизведения музыки
    boolean isPrepared = false; // Флаг готовности медиаплеера

    //Конструктор - принимает дескриптор аудиофайла
    public MusicGame(AssetFileDescriptor assetFileDescriptor) {
        mediaPlayer = new MediaPlayer(); // Создаем MediaPlayer
        try {
            //Устанавливаем источник музыки (из assets)
            mediaPlayer.setDataSource(assetFileDescriptor.getFileDescriptor(),
                    assetFileDescriptor.getStartOffset(),
                    assetFileDescriptor.getLength());
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            mediaPlayer.prepare(); //Подготавливаем плеер к воспроизведению
        } catch (IOException e) {
            e.printStackTrace();
        }
        isPrepared = true; //Плеер готов

        mediaPlayer.setOnCompletionListener(this); // Устанавливаем слушатель окончания
    }

    //Воспроизведение музыки
    public void play(boolean looping, float volume){
        if(mediaPlayer.isPlaying()){
            return; //Если уже играет, ничего не делаем
        }

        synchronized (this){
            if(!isPrepared){ //Если плеер не готов
                try {
                    mediaPlayer.prepare(); // Подготавливаем заново
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            mediaPlayer.setLooping(looping); // Устанавливаем зацикливание
            mediaPlayer.setVolume(volume, volume); // Устанавливаем громкость
            mediaPlayer.start(); // Стартуем воспроизведение
        }
    }

    //Остановка воспроизведения
    public void stop(){
        mediaPlayer.stop(); //Останавливаем
        synchronized (this){
            isPrepared = false; //Плеер больше не готов
        }
    }

    //Освобождение ресурсов
    public void dispose(){
        mediaPlayer.stop(); //Останавливаем
        mediaPlayer.release(); //Освобождаем ресурсы
    }

    //Обработчик окончания воспроизведения
    @Override
    public void onCompletion(MediaPlayer mp) {
        synchronized (this){
            isPrepared = false; //При окончании плеер перестает быть готовым
        }
    }
}