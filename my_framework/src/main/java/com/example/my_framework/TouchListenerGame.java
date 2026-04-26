package com.example.my_framework;

import android.view.MotionEvent;
import android.view.View;

public class TouchListenerGame implements View.OnTouchListener {

    //Координаты касания (с учетом масштабирования)
    float touchX;
    float touchY;

    //Флаги состояния касания
    boolean isTouchDown; //Флаг нажатия
    boolean isTouchUp;   //Флаг отпускания

    //Масштабирование координат (соотношение размера сцены и экрана)
    float sceneWidth;
    float sceneHeight;

    //Конструктор - устанавливает слушатель касаний на View и сохраняет масштабы
    public TouchListenerGame(View view, float sceneWidth, float sceneHeight) {
        view.setOnTouchListener(this); //Назначаем текущий класс слушателем
        this.sceneWidth = sceneWidth;  //Сохраняем масштаб по ширине
        this.sceneHeight = sceneHeight; //Сохраняем масштаб по высоте
    }

    //Обработчик событий касания
    @Override
    public boolean onTouch(View view, MotionEvent event) {
        synchronized (this){
            //Сбрасываем флаги перед обработкой
            isTouchDown = false;
            isTouchUp = false;

            switch (event.getAction()){
                case MotionEvent.ACTION_DOWN: //Палец коснулся экрана
                    touchX = event.getX() * sceneWidth;  //Преобразуем координату X в координаты сцены
                    touchY = event.getY() * sceneHeight; //Преобразуем координату Y в координаты сцены
                    isTouchDown = true;  //Устанавливаем флаг нажатия
                    isTouchUp = false;   //Сбрасываем флаг отпускания
                    break;

                case MotionEvent.ACTION_UP: //Палец оторвался от экрана
                    touchX = event.getX() * sceneWidth;  //Преобразуем координату X в координаты сцены
                    touchY = event.getY() * sceneHeight; //Преобразуем координату Y в координаты сцены
                    isTouchDown = false; //Сбрасываем флаг нажатия
                    isTouchUp = true;    //Устанавливаем флаг отпускания
                    break;
            }
        }
        return true; //Сообщаем, что событие обработано
    }

    //Проверка касания (отпускания) в заданной прямоугольной области
    public boolean getTouchUp(int x, int y, int touchWidth, int touchHeight){
        if(isTouchUp){ //Если было событие отпускания
            //Проверяем, попадает ли точка касания в область
            if(touchX >= x && touchX <= x + touchWidth - 1 &&
                    touchY <= y && touchY >= y - (touchHeight - 1)){
                isTouchUp = false; //Сбрасываем флаг после обработки
                return true; //Касание было в нужной области
            }
        }
        return false; //Касания не было или не в нужной области
    }

    //Проверка нажатия в заданной прямоугольной области
    public boolean getTouchDown(int x, int y, int touchWidth, int touchHeight){
        if(isTouchDown){ //Если было событие нажатия
            //Проверяем, попадает ли точка касания в область
            if(touchX >= x && touchX <= x + touchWidth - 1 &&
                    touchY <= y && touchY >= y - (touchHeight - 1)){
                isTouchDown = false; // Сбрасываем флаг после обработки
                return true; //Касание было в нужной области
            }
        }
        return false; //Касания не было или не в нужной области
    }
}