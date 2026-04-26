package com.example.gravity.generators;

import com.example.gravity.objects.MainPlayer;
import com.example.gravity.objects.Protector;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.utilits.UtilTimerDelay;

public class GeneratorGifts {
    private Protector mProtector; //Объект подарка (щита)
    private UtilTimerDelay timerProtector; //Таймер для управления появлением подарков
    private int maxScreenY; //Максимальная координата Y экрана
    private int maxScreenX; //Максимальная координата X экрана
    private int minScreenY; //Минимальная координата Y (нижняя граница)
    private int minScreenX; //Минимальная координата X (левая граница)

    public GeneratorGifts(int sceneWidth, int sceneHeight, int minScreenY) {
        init(sceneWidth, sceneHeight, minScreenY); //Инициализация генератора подарков
    }

    private void init(int sceneWidth, int sceneHeight, int minScreenY) {
        this.maxScreenX = sceneWidth; //Сохраняем ширину экрана
        this.maxScreenY = sceneHeight; //Сохраняем высоту экрана
        this.minScreenY = minScreenY; //Сохраняем нижнюю границу
        this.minScreenX = 0; //Левая граница экрана
        mProtector = new Protector(maxScreenX, maxScreenY, minScreenY); //Создаем новый подарок
        timerProtector = new UtilTimerDelay(); //Создаем таймер
        timerProtector.startTimer(); //Запускаем таймер
    }

    public void update(double speedPlayer) {
        //Если прошло 8 секунд и щиты не активны, обновляем позицию подарка
        if(timerProtector.timerDelay(8) && (!MainPlayer.isShieldsOn())){
            mProtector.update(speedPlayer); //Обновляем позицию подарка со скоростью игрока

            //Если подарок ушел за левый край экрана
            if(mProtector.getX() < minScreenX){
                mProtector = null; //Удаляем старый подарок
                mProtector = new Protector(maxScreenX, maxScreenY, minScreenY); //Создаем новый подарок
                timerProtector.startTimer(); //Перезапускаем таймер
            }
        }
    }

    public void drawing(GraphicsGame graphicsFW){
        mProtector.drawing(graphicsFW); //Рисуем подарок на экране
    }

    public Protector getmProtector() {
        return mProtector; //Возвращаем объект подарка для проверки столкновений
    }

    public void hitProtectorWithPlayer(){
        mProtector = null; //Удаляем подобранный подарок
        mProtector = new Protector(maxScreenX, maxScreenY, minScreenY); //Создаем новый подарок
        timerProtector.startTimer(); //Перезапускаем таймер
    }
}