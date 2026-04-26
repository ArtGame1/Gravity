package com.example.gravity.objects;

import android.graphics.Rect;

import com.example.gravity.clases.GameManager;
import com.example.my_framework.AnimationGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.ObjectGame;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.utilits.UtilTimerDelay;

public class MainPlayer extends ObjectGame {
    //Константы физики игрока
    final int GRAVITY = -3; //Сила гравитации
    final int MAX_SPEED = 15; //Максимальная скорость полета
    final int MIN_SPEED = 1; //Минимальная скорость полета

    //Анимации игрока
    AnimationGame animMainPlayer; //Обычная анимация
    AnimationGame animMainPlayerBoost; //Анимация с ускорением
    AnimationGame animExplosionPlayer; //Анимация взрыва
    AnimationGame animPlayerShieldsOn; //Анимация с активным щитом
    AnimationGame animPlayerShieldsOnBoost; //Анимация с щитом и ускорением

    CoreGame coreFW; //Ссылка на игровой движок

    //Таймеры для различных эффектов
    UtilTimerDelay timerOnShieldHit; //Таймер эффекта попадания по щиту
    UtilTimerDelay timerOnGameOver; //Таймер завершения игры
    UtilTimerDelay timerShieldsOn; //Таймер длительности щита

    boolean boosting; //Флаг ускорения
    private int shieldsPlayer; //Количество щитов (жизней)
    boolean hitEnemy; //Флаг попадания во врага
    boolean isGameOver; //Флаг окончания игры
    static boolean shieldsOn; //Флаг активного щита (защиты)

    public MainPlayer(CoreGame coreFW, int maxScreenX, int maxScreenY, int minScreenY) {
        shieldsOn = false; //Изначально щит не активен
        x = 20; //Начальная позиция по X (слева)
        y = 200; //Начальная позиция по Y
        speed = GameManager.SPEED_ANIMATION; //Начальная скорость анимации
        shieldsPlayer = 100; //Начальное количество щитов (жизней)
        boosting = false; //Ускорение отключено
        hitEnemy = false; //Нет попадания
        isGameOver = false; //Игра активна

        radius = ResourceGame.sSpritePlayer.get(0).getWidth() / 4; //Радиус для столкновений

        //Инициализация таймеров
        timerOnShieldHit = new UtilTimerDelay();
        timerOnGameOver = new UtilTimerDelay();
        timerShieldsOn = new UtilTimerDelay();

        this.coreFW = coreFW; //Сохраняем ссылку на движок
        this.maxScreenX = maxScreenX; //Сохраняем ширину экрана
        this.maxScreenY = maxScreenY - ResourceGame.sSpritePlayer.get(0).getHeight(); //Корректируем высоту
        this.minScreenY = minScreenY; //Сохраняем нижнюю границу
        initAnimation(); //Инициализируем анимации
    }

    private void initAnimation() {
        //Обычная анимация игрока
        animMainPlayer = new AnimationGame(speed, ResourceGame.sSpritePlayer.get(0),
                ResourceGame.sSpritePlayer.get(1),
                ResourceGame.sSpritePlayer.get(2),
                ResourceGame.sSpritePlayer.get(3));

        //Анимация ускорения
        animMainPlayerBoost = new AnimationGame(speed, ResourceGame.sSpritePlayerBoost.get(0),
                ResourceGame.sSpritePlayerBoost.get(1),
                ResourceGame.sSpritePlayerBoost.get(2),
                ResourceGame.sSpritePlayerBoost.get(3));

        //Анимация взрыва
        animExplosionPlayer = new AnimationGame(speed,
                ResourceGame.sSpriteExplosionPlayer.get(0),
                ResourceGame.sSpriteExplosionPlayer.get(1),
                ResourceGame.sSpriteExplosionPlayer.get(2),
                ResourceGame.sSpriteExplosionPlayer.get(3));

        //Анимация с активным щитом
        animPlayerShieldsOn = new AnimationGame(speed,
                ResourceGame.sSpritePlayerShieldsOn.get(0),
                ResourceGame.sSpritePlayerShieldsOn.get(1),
                ResourceGame.sSpritePlayerShieldsOn.get(2),
                ResourceGame.sSpritePlayerShieldsOn.get(3));

        //Анимация с щитом и ускорением
        animPlayerShieldsOnBoost = new AnimationGame(speed,
                ResourceGame.sSpritePlayerShieldsOnBoost.get(0),
                ResourceGame.sSpritePlayerShieldsOnBoost.get(1),
                ResourceGame.sSpritePlayerShieldsOnBoost.get(2),
                ResourceGame.sSpritePlayerShieldsOnBoost.get(3));
    }

    public void update() {
        //Проверка нажатия на экран (начало ускорения)
        if(coreFW.getmTouchListenerFW().getTouchDown(0, maxScreenY, maxScreenX, maxScreenY)){
            startBoosting();
        }
        //Проверка отпускания экрана (остановка ускорения)
        if(coreFW.getmTouchListenerFW().getTouchUp(0, maxScreenY, maxScreenX, maxScreenY)){
            stopBoosting();
        }

        updateBoosting(); //Обновляем состояние ускорения и позицию

        //Создаем хитбокс для столкновений
        hitBox = new Rect(x, y,
                ResourceGame.sSpritePlayer.get(0).getWidth(),
                ResourceGame.sSpritePlayer.get(0).getHeight());

        //Если игра окончена, проигрываем анимацию взрыва
        if(isGameOver){
            animExplosionPlayer.runAnimation();
        }
    }

    private void updateBoosting(){
        //Изменение скорости при ускорении
        if(boosting){
            speed += 0.1; //Увеличиваем скорость
        } else {
            speed -= 3; //Уменьшаем скорость
        }
        //Ограничиваем скорость пределами
        if(speed > MAX_SPEED){
            speed = MAX_SPEED;
        }
        if(speed < MIN_SPEED){
            speed = MIN_SPEED;
        }

        //Обновляем позицию по Y (движение вверх/вниз)
        y -= speed + GRAVITY;
        //Ограничиваем позицию пределами экрана
        if(y < minScreenY){
            y = minScreenY;
        }
        if(y > maxScreenY){
            y = maxScreenY;
        }

        //Деактивируем щит через 5 секунд
        if(timerShieldsOn.timerDelay(5)){
            shieldsOn = false;
        }

        //Выбор анимации в зависимости от состояния
        if(boosting){
            if(shieldsOn){
                animPlayerShieldsOnBoost.runAnimation(); //Ускорение с щитом
            } else {
                animMainPlayerBoost.runAnimation(); //Просто ускорение
            }
        } else if(shieldsOn){
            animPlayerShieldsOn.runAnimation(); //Обычное движение с щитом
        } else {
            animMainPlayer.runAnimation(); //Обычное движение
        }
    }

    private void stopBoosting() {
        boosting = false; //Останавливаем ускорение
    }

    private void startBoosting() {
        boosting = true; //Запускаем ускорение
    }

    public void drawing(GraphicsGame graphicsFW){
        if(!isGameOver){ //Если игра не окончена
            if(!hitEnemy){ //Если нет попадания
                if(boosting){
                    if(shieldsOn){
                        animPlayerShieldsOnBoost.drawingAnimation(graphicsFW, x, y); //Ускорение с щитом
                    } else {
                        animMainPlayerBoost.drawingAnimation(graphicsFW, x, y); //Просто ускорение
                    }
                } else if(shieldsOn){
                    animPlayerShieldsOn.drawingAnimation(graphicsFW, x, y); //Обычное движение с щитом
                } else {
                    animMainPlayer.drawingAnimation(graphicsFW, x, y); //Обычное движение
                }
            } else {
                // Рисуем эффект попадания по щиту
                graphicsFW.drawTexture(ResourceGame.sShieldHitEnemy, x, y);
                hitEnemy = !timerOnShieldHit.timerDelay(0.2); //Эффект длится 0.2 секунды
            }
        } else {
            //Рисуем анимацию взрыва при окончании игры
            animExplosionPlayer.drawingAnimation(graphicsFW, x, y);
            if(timerOnGameOver.timerDelay(0.5)){
                GameManager.gameOver = true; //Устанавливаем флаг окончания игры
            }
        }
    }

    public double getSpeedPlayer(){
        return speed; //Возвращаем текущую скорость игрока
    }

    public int getShieldsPlayer(){
        return shieldsPlayer; //Возвращаем количество щитов (жизней)
    }

    public void hitEnemy(){
        if(!shieldsOn){ //Если щит не активен
            shieldsPlayer--; //Уменьшаем количество жизней
            if(shieldsPlayer < 0){ //Если жизни кончились
                ResourceGame.sSoundExplode.play(1); //Звук взрыва
                isGameOver = true; //Игра окончена
                timerOnGameOver.startTimer(); //Запускаем таймер окончания игры
            }
            hitEnemy = true; //Устанавливаем флаг попадания
            timerOnShieldHit.startTimer(); //Запускаем таймер эффекта попадания
        }
    }

    public static boolean isShieldsOn() {
        return shieldsOn; //Возвращаем состояние щита
    }

    public void hitProtector(){
        shieldsOn = true; //Активируем щит
        timerShieldsOn.startTimer(); //Запускаем таймер щита
    }
}