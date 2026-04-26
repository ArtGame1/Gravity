package com.example.gravity.generators;

import android.graphics.Color;

import com.example.gravity.objects.Star;
import com.example.my_framework.GraphicsGame;

import java.util.ArrayList;

public class GeneratorBackground {
    private ArrayList<Star> mStarArrayList = new ArrayList<>(); //Список всех звезд на фоне

    public GeneratorBackground(int sceneWidth, int sceneHeight, int minScreenY){
        int starsSpeak = 50; //Количество звезд на экране
        for(int i = 0; i < starsSpeak; i++) {
            Star star = new Star(sceneWidth, sceneHeight, minScreenY); //Создаем новую звезду со случайными координатами
            mStarArrayList.add(star); //Добавляем звезду в список
        }
    }

    public void update(double speedPlayer) {
        //Обновляем позиции всех звезд в зависимости от скорости игрока
        for(int i = 0; i < mStarArrayList.size(); i++) {
            mStarArrayList.get(i).update(speedPlayer);
        }
    }

    public void drawing(GraphicsGame graphicsFW){
        //Рисуем все звезды белыми пикселями
        for(int i = 0; i < mStarArrayList.size(); i++) {
            graphicsFW.drawPixel(mStarArrayList.get(i).getX(), mStarArrayList.get(i).getY(), Color.WHITE);
        }
    }
}