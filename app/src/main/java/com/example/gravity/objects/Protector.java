package com.example.gravity.objects;

import android.graphics.Rect;

import com.example.gravity.clases.GameManager;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.AnimationGame;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.ObjectGame;
import com.example.my_framework.utilits.UtilRandomFW;

public class Protector extends ObjectGame {
    private AnimationGame mAnimProtector; //Анимация подарка (щита)

    public Protector(int maxScreenX, int maxScreenY, int minScreenY) {
        this.maxScreenX = maxScreenX; //Сохраняем ширину экрана
        this.maxScreenY = maxScreenY - ResourceGame.sSpriteProtector.get(0).getHeight(); //Корректируем высоту
        this.minScreenY = minScreenY; //Сохраняем нижнюю границу
        this.minScreenX = 0; //Левая граница экрана
        x = maxScreenX; //Начальная позиция - справа за экраном
        y = UtilRandomFW.getGap(minScreenY, maxScreenY); //Случайная высота появления
        radius = ResourceGame.sSpriteProtector.get(0).getWidth() / 2; //Радиус для столкновений

        //Создаем хитбокс для столкновений
        hitBox = new Rect(x, y,
                ResourceGame.sSpriteProtector.get(0).getWidth(),
                ResourceGame.sSpriteProtector.get(0).getHeight());

        //Создаем анимацию подарка (4 кадра)
        mAnimProtector = new AnimationGame(GameManager.SPEED_ANIMATION,
                ResourceGame.sSpriteProtector.get(0),
                ResourceGame.sSpriteProtector.get(1),
                ResourceGame.sSpriteProtector.get(2),
                ResourceGame.sSpriteProtector.get(3));
    }

    public void update(double speedPlayer){
        x -= speed; //Движение влево с собственной скоростью
        x -= speedPlayer; //Движение влево со скоростью игрока

        if(x < minScreenX){ //Если подарок ушел за левый край
            y = UtilRandomFW.getGap(minScreenY, maxScreenY); //Новая случайная высота
        }

        mAnimProtector.runAnimation(); //Обновляем анимацию

        //Обновляем хитбокс
        hitBox = new Rect(x, y,
                ResourceGame.sSpriteEnemy.get(0).getWidth(),
                ResourceGame.sSpriteEnemy.get(0).getHeight());
    }

    public void drawing(GraphicsGame graphicsFW){
        mAnimProtector.drawingAnimation(graphicsFW, x, y); //Рисуем анимацию подарка
    }
}