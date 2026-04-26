package com.example.my_framework;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import java.util.Date;

public class LoopGame extends SurfaceView implements Runnable{

    //Константы для управления FPS
    private final float FPS = 60; //Целевое количество кадров в секунду
    private final float SECOND = 1000000000; //Количество наносекунд в секунде
    private final float UPDATE_TIME = SECOND / FPS; //Время на один кадр (наносекунды)

    private boolean running = false; //Флаг работы игрового цикла

    Thread gameThread = null; //Поток игрового цикла
    CoreGame coreFW; //Ссылка на основной движок
    Bitmap frameBuffer; //Буфер кадра для рисования
    SurfaceHolder surfaceHolder; //Холдер поверхности для рисования
    Canvas canvas; //Холст для рисования
    Rect rect; //Прямоугольник для отображения буфера

    //Переменные для отладки FPS
    float updates = 0; //Счетчик обновлений
    float drawing = 0; //Счетчик отрисовок
    long timer = 0; //Таймер для отсчета секунды

    public LoopGame(CoreGame coreFW, Bitmap frameBuffer){
        super(coreFW);
        this.frameBuffer = frameBuffer; //Сохраняем буфер кадра
        this.coreFW = coreFW; //Сохраняем ссылку на движок
        this.surfaceHolder = getHolder(); //Получаем холдер поверхности
        rect = new Rect(); //Создаем прямоугольник
        canvas = new Canvas(); //Создаем холст
    }

    @Override
    public void run() {
        float lastTime = System.nanoTime(); //Время последнего кадра
        float delta = 0; //Накопленное время
        timer = System.currentTimeMillis(); //Засекаем время для отладки

        while (running){
            float nowTime = System.nanoTime(); //Текущее время
            float elapsedTime = nowTime - lastTime; //Прошедшее время с последнего кадра
            lastTime = nowTime;
            delta += elapsedTime / UPDATE_TIME; //Добавляем к накопленному времени

            //Если накопили достаточно времени для обновления
            if(delta > 1){
                updateGame(); //Обновляем игровую логику
                drawingGame(); //Отрисовываем кадр
                delta--; //Уменьшаем накопленное время
            }

            //Отладочная информация (раз в секунду выводим FPS)
            if(System.currentTimeMillis() - timer > 1000){
                Date date = new Date();
                //System.out.println("UPDATES = " + updates + " DRAWING " + drawing + " " + date.toString());
                updates = 0; //Сбрасываем счетчик обновлений
                drawing = 0; //Сбрасываем счетчик отрисовок
                timer += 1000; //Сдвигаем таймер на следующую секунду
            }
        }
    }

    //Обновление игровой логики
    private void updateGame() {
        updates++; //Увеличиваем счетчик обновлений
        coreFW.getCurrentScene().update(); //Обновляем текущую сцену
    }

    // Отрисовка кадра
    private void drawingGame() {
        drawing++; //Увеличиваем счетчик отрисовок

        //Проверяем, доступна ли поверхность для рисования
        if(surfaceHolder.getSurface().isValid()){
            canvas = surfaceHolder.lockCanvas(); //Блокируем холст для рисования
            canvas.getClipBounds(rect); //Получаем границы области рисования
            canvas.drawBitmap(frameBuffer, null, rect, null); //Рисуем буфер на экране
            coreFW.getCurrentScene().drawing(); //Рисуем содержимое текущей сцены
            surfaceHolder.unlockCanvasAndPost(canvas); //Отправляем холст на экран
        }
    }

    //Запуск игрового цикла
    public void startGame() {
        if(running){
            return; //Если уже запущен, ничего не делаем
        }
        running = true; //Устанавливаем флаг работы
        gameThread = new Thread(this); // Создаем новый поток
        gameThread.start(); //Запускаем поток
    }

    //Остановка игрового цикла
    public void stopGame() {
        if(!running){
            return; //Если уже остановлен, ничего не делаем
        }
        running = false; //Сбрасываем флаг работы

        //Ожидаем завершения потока
        try {
            gameThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}