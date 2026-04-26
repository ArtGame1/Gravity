package com.example.my_framework;

import android.graphics.Bitmap;

public class AnimationGame {

    //Переменные для управления анимацией
    double speedAnimation; //Скорость смены кадров (чем выше, тем медленнее)
    int delayIndex;        //Счетчик задержки между кадрами
    int countFrames;       //Текущий индекс кадра (0,1,2,3)
    int frames;            //Общее количество кадров (4)

    //Кадры анимации
    Bitmap sprite;   //Текущий отображаемый кадр
    Bitmap sprite1;  //1-й кадр анимации
    Bitmap sprite2;  //2-й кадр анимации
    Bitmap sprite3;  //3-й кадр анимации
    Bitmap sprite4;  //4-й кадр анимации

    //Конструктор - принимает скорость анимации и 4 кадра
    public AnimationGame(double speedAnimation,
                         Bitmap sprite1,
                         Bitmap sprite2,
                         Bitmap sprite3,
                         Bitmap sprite4) {

        sprite = sprite1; //Начинаем с первого кадра
        this.sprite1 = sprite1;
        this.sprite2 = sprite2;
        this.sprite3 = sprite3;
        this.sprite4 = sprite4;
        this.speedAnimation = speedAnimation;
        frames = 4; //Всего 4 кадра в анимации
    }

    //Обновление анимации (вызывается каждый кадр игры)
    public void runAnimation(){
        delayIndex++; //Увеличиваем счетчик задержки

        //Если прошло достаточно времени для смены кадра
        if(delayIndex > speedAnimation){
            delayIndex = 0;   //Сбрасываем счетчик
            nextFrame();      //Переключаемся на следующий кадр
        }
    }

    //Переключение на следующий кадр анимации
    private void nextFrame() {
        //Выбираем спрайт в зависимости от текущего индекса кадра
        if(countFrames == 0){
            sprite = sprite1;
        }
        if(countFrames == 1){
            sprite = sprite2;
        }
        if(countFrames == 2){
            sprite = sprite3;
        }
        if(countFrames == 3){
            sprite = sprite4;
        }

        countFrames++; //Переходим к следующему кадру

        //Если дошли до конца, начинаем сначала
        if(countFrames > frames){
            countFrames = 0;
        }
    }

    //Отрисовка текущего кадра анимации
    public void drawingAnimation(GraphicsGame graphicsFW, int x, int y){
        graphicsFW.drawTexture(sprite, x, y);
    }
}