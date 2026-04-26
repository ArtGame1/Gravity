package com.example.gravity.objects;

import com.example.my_framework.ObjectGame;
import com.example.my_framework.utilits.UtilRandomFW;

public class Star extends ObjectGame {

    public Star(int sceneWidth, int sceneHeight, int minScreenY) {
        this.maxScreenX = sceneWidth; //Сохраняем ширину экрана
        this.maxScreenY = sceneHeight; //Сохраняем высоту экрана
        this.minScreenX = 0; //Левая граница экрана
        this.minScreenY = minScreenY; //Сохраняем нижнюю границу
        this.speed = 2; //Скорость движения звезды
        this.x = UtilRandomFW.getCasualNumber(maxScreenX); //Случайная начальная позиция по X
        this.y = UtilRandomFW.getGap(minScreenY, maxScreenY); //Случайная начальная позиция по Y
    }

    public void update(double speedPlayer) {
        x -= speedPlayer; //Движение влево со скоростью игрока
        x -= speed; //Движение влево с собственной скоростью

        if(x < 0){ //Если звезда ушла за левый край
            x = maxScreenX; //Перемещаем в правый край
            y = UtilRandomFW.getGap(minScreenY, maxScreenY); //Новая случайная высота
        }
    }

    public int getX(){
        return x; //Возвращаем координату X звезды
    }

    public int getY(){
        return y; //Возвращаем координату Y звезды
    }
}