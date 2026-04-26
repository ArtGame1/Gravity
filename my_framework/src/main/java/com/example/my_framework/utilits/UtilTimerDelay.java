package com.example.my_framework.utilits;

public class UtilTimerDelay {

    //Переменные для хранения времени (в секундах)
    double startTime;    //Время начала отсчета
    double nowTime;      //Текущее время
    double elapsedTime;  //Прошедшее время с момента старта

    final double SECOND = 1000000000; // Константа для перевода наносекунд в секунды

    //Запуск таймера - сохраняем текущее время в секундах
    public void startTimer(){
        startTime = System.nanoTime() / SECOND; // Переводим наносекунды в секунды
    }

    //Проверка, прошло ли указанное количество секунд
    public boolean timerDelay(double second){
        nowTime = System.nanoTime() / SECOND; // Получаем текущее время в секундах
        elapsedTime = nowTime - startTime;    // Вычисляем прошедшее время

        if(elapsedTime > second){
            return true; //Указанное время прошло
        }

        return false; //Время еще не прошло
    }
}