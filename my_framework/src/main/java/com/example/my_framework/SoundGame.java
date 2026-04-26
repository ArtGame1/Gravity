package com.example.my_framework;

import android.media.SoundPool;

public class SoundGame {

    int sound; // Идентификатор загруженного звука в SoundPool
    SoundPool soundPool; // Звуковой пул для воспроизведения

    // Конструктор - принимает идентификатор звука и SoundPool
    public SoundGame(int sound, SoundPool soundPool) {
        this.sound = sound; // Сохраняем идентификатор звука
        this.soundPool = soundPool; // Сохраняем ссылку на SoundPool
    }

    // Воспроизведение звука с указанной громкостью
    public void play(float volume){
        // Параметры: звук, громкость левого канала, правого канала, приоритет, количество повторов, скорость
        soundPool.play(sound, volume, volume, 0, 0, 1);
    }

    // Освобождение ресурсов звука
    public void dispose(){
        soundPool.unload(sound); // Выгружаем звук из SoundPool
    }
}