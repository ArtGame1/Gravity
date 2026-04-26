package com.example.gravity.clases;

import com.example.gravity.generators.GeneratorBackground;
import com.example.gravity.generators.GeneratorEnemy;
import com.example.gravity.generators.GeneratorGifts;
import com.example.gravity.objects.HUD;
import com.example.gravity.objects.MainPlayer;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CollisionDetect;
import com.example.my_framework.CoreGame;
import com.example.my_framework.GraphicsGame;

public class GameManager {
    //RegionFields
    public final static double SPEED_ANIMATION = 3; //Скорость анимации игровых объектов
    private int mMaxScreenY; //Максимальная координата Y экрана
    private int mMaxScreenX; //Максимальная координата X экрана
    private int mMinScreenY; //Минимальная координата Y (нижняя граница для игрока)
    private int mPassedDistance; //Пройденная дистанция (очки)
    private int mCurrentSpeedPlayer; //Текущая скорость игрока
    private int mCurrentShieldsPlayer; //Текущее количество щитов игрока
    public static boolean gameOver; //Флаг окончания игры
    private MainPlayer mMainPlayer; //Главный игрок
    private GeneratorBackground mGeneratorBackground; //Генератор фона
    private GeneratorEnemy mGeneratorEnemy; //Генератор врагов
    private GeneratorGifts mGeneratorGifts; //Генератор подарков (щитов)
    private HUD mHud; //Интерфейс пользователя (очки, скорость, щиты)
    //endregion

    public GameManager(CoreGame coreFW, int sceneWidth, int sceneHeight){
        init(coreFW, sceneWidth, sceneHeight); //Вызов инициализации при создании менеджера
    }

    private void init(CoreGame coreFW, int sceneWidth, int sceneHeight) {
        mHud = new HUD(coreFW); //Создаем HUD (интерфейс)
        int mMaxScreenX = sceneWidth; //Сохраняем ширину экрана
        int mMaxScreenY = sceneHeight; //Сохраняем высоту экрана
        int mMinScreenY = mHud.getHEIGHT_HUD(); //Нижняя граница (высота HUD)
        mMainPlayer = new MainPlayer(coreFW, mMaxScreenX, mMaxScreenY, mMinScreenY); //Создаем игрока
        mGeneratorBackground = new GeneratorBackground(sceneWidth, sceneHeight, mMinScreenY); //Создаем генератор фона
        mGeneratorGifts = new GeneratorGifts(sceneWidth, sceneHeight, mMinScreenY); //Создаем генератор подарков
        mGeneratorEnemy = new GeneratorEnemy(sceneWidth, sceneHeight, mMinScreenY); //Создаем генератор врагов
        gameOver = false; //Игра активна
    }

    public void update(){
        mGeneratorBackground.update(mMainPlayer.getSpeedPlayer()); //Обновляем фон со скоростью игрока
        mMainPlayer.update(); //Обновляем состояние игрока
        mGeneratorEnemy.update(mMainPlayer.getSpeedPlayer()); //Обновляем врагов со скоростью игрока
        mGeneratorGifts.update(mMainPlayer.getSpeedPlayer()); //Обновляем подарки со скоростью игрока
        mPassedDistance += mMainPlayer.getSpeedPlayer(); //Увеличиваем пройденную дистанцию
        mCurrentSpeedPlayer = (int)mMainPlayer.getSpeedPlayer() * 60; //Текущая скорость для отображения (умножаем для красоты)
        mCurrentShieldsPlayer = mMainPlayer.getShieldsPlayer(); //Получаем текущее количество щитов
        mHud.update(mPassedDistance, mCurrentSpeedPlayer, mCurrentShieldsPlayer); // Обновляем HUD
        checkHit(); //Проверяем столкновения
    }

    private void checkHit(){
        //Проверяем столкновение игрока с каждым врагом
        for(int i = 0; i < mGeneratorEnemy.enemyArrayList.size(); i++){
            if(CollisionDetect.collisionDetect(mMainPlayer, mGeneratorEnemy.enemyArrayList.get(i))){
                ResourceGame.sSoundHit.play(1); //Проигрываем звук попадания
                mMainPlayer.hitEnemy(); //Игрок получает урон от врага
                mGeneratorEnemy.hitPlayer(mGeneratorEnemy.enemyArrayList.get(i)); //Уничтожаем врага
            }
        }
        //Проверяем столкновение игрока с подарком (щитом)
        if(CollisionDetect.collisionDetect(mMainPlayer, mGeneratorGifts.getmProtector())){
            hitPlayerWithProtector(); //Игрок подобрал щит
        }
    }

    private void hitPlayerWithProtector() {
        mMainPlayer.hitProtector(); //Увеличиваем щиты игрока
        mGeneratorGifts.hitProtectorWithPlayer(); //Уничтожаем подарок
    }

    public void drawing(GraphicsGame graphicsFW){
        mMainPlayer.drawing(graphicsFW); //Рисуем игрока
        mGeneratorBackground.drawing(graphicsFW); //Рисуем фон
        mGeneratorGifts.drawing(graphicsFW); //Рисуем подарки
        mGeneratorEnemy.drawing(graphicsFW); //Рисуем врагов
        mHud.drawing(graphicsFW); //Рисуем HUD (очки, скорость, щиты)
    }

    public int getPassedDistance() {
        return mPassedDistance; //Возвращаем пройденную дистанцию
    }
}