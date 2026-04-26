package com.example.gravity.utilits;

import android.graphics.Bitmap;
import android.graphics.Typeface;

import com.example.my_framework.MusicGame;
import com.example.my_framework.SoundGame;

import java.util.ArrayList;

public class ResourceGame {
    // Текстурный атлас (основная текстура со всеми спрайтами)
    public static Bitmap sTextureAtlas;

    // Анимация обычного игрока (4 кадра)
    public static ArrayList<Bitmap> sSpritePlayer;

    // Анимация игрока в режиме ускорения (4 кадра)
    public static ArrayList<Bitmap> sSpritePlayerBoost;

    // Анимация врага (4 кадра)
    public static ArrayList<Bitmap> sSpriteEnemy;

    // Анимация игрока с активным щитом (4 кадра)
    public static ArrayList<Bitmap> sSpritePlayerShieldsOn;

    // Анимация игрока с щитом в режиме ускорения (4 кадра)
    public static ArrayList<Bitmap> sSpritePlayerShieldsOnBoost;

    //Анимация подарка/щита (4 кадра)
    public static ArrayList<Bitmap> sSpriteProtector;

    //Эффект попадания по щиту
    public static Bitmap sShieldHitEnemy;

    //Анимация взрыва игрока (4 кадра)
    public static ArrayList<Bitmap> sSpriteExplosionPlayer;

    //Фоновая музыка игры
    public static MusicGame sMainMusicGame;

    //Звук попадания во врага
    public static SoundGame sSoundHit;

    //Звук взрыва
    public static SoundGame sSoundExplode;

    //Звук нажатия кнопки
    public static SoundGame sSoundTouch;

    //Шрифт для главного меню
    public static Typeface mainMenuFont;
}