package com.example.gravity.objects;

import android.graphics.Rect;

import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.AnimationGame;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.ObjectGame;
import com.example.my_framework.utilits.UtilRandomFW;

public class Enemy extends ObjectGame {

    private AnimationGame mAnimEnemy; //Анимация врага

    public Enemy(int maxScreenX, int maxScreenY, int minScreenY, int enemyType) {
        init(maxScreenX, maxScreenY, minScreenY); //Базовая инициализация
        initTypeEnemy(enemyType); //Инициализация в зависимости от типа врага
    }

    private void initTypeEnemy(int enemyType){
        switch (enemyType){
            case 1: //Обычный враг
                speed = UtilRandomFW.getGap(1, 6); //Случайная скорость от 1 до 6
                mAnimEnemy = new AnimationGame(3, //Анимация с задержкой 3 кадра
                        ResourceGame.sSpriteEnemy.get(0),
                        ResourceGame.sSpriteEnemy.get(1),
                        ResourceGame.sSpriteEnemy.get(2),
                        ResourceGame.sSpriteEnemy.get(3));
                break;
            case 2: //Другой тип врага (пока не реализован)
                speed = UtilRandomFW.getGap(4, 9); //Более высокая скорость
                break;
        }
    }

    private void init(int maxScreenX, int maxScreenY, int minScreenY){
        this.maxScreenX = maxScreenX; //Сохраняем ширину экрана
        this.maxScreenY = maxScreenY - ResourceGame.sSpriteEnemy.get(0).getHeight(); //Корректируем высоту
        this.minScreenY = minScreenY; //Сохраняем нижнюю границу
        this.minScreenX = 0; //Левая граница экрана
        x = maxScreenX; //Начальная позиция - справа за экраном
        y = UtilRandomFW.getGap(minScreenY, maxScreenY); //Случайная высота появления
        radius = ResourceGame.sSpriteEnemy.get(0).getWidth() / 4; //Радиус для столкновений
    }

    public void update(double speedPlayer){
        x -= speed; //Движение влево с собственной скоростью
        x -= speedPlayer; //Движение влево со скоростью игрока
        if(x < minScreenX){ //Если враг ушел за левый край
            x = maxScreenX; //Перемещаем в правый край
            y = UtilRandomFW.getGap(minScreenY, maxScreenY); //Новая случайная высота
        }
        mAnimEnemy.runAnimation(); //Обновляем анимацию
        hitBox = new Rect(x, y, //Создаем хитбокс для столкновений
                ResourceGame.sSpriteEnemy.get(0).getWidth(),
                ResourceGame.sSpriteEnemy.get(0).getHeight());
    }

    public void drawing(GraphicsGame graphicsFW){
        mAnimEnemy.drawingAnimation(graphicsFW, x, y); //Рисуем анимацию врага
    }
}