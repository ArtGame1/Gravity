package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.gravity.clases.GameManager;
import com.example.gravity.utilits.SettingsGame;
import com.example.gravity.utilits.ResourceGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class GameScene extends SceneGame {

    //Перечисление состояний игры
    enum GameState{
        READY,     //Готов к началу
        RUNNING,   //Игра активна
        PAUSE,     //Пауза
        GAME_OVER  //Игра окончена
    }

    GameState gameState; //Текущее состояние игры
    GameManager gameManager; //Менеджер игры (управляет всей игровой логикой)

    public GameScene(CoreGame coreFW) {
        super(coreFW);
        gameState = GameState.READY; //Начинаем с состояния READY
        gameManager = new GameManager(coreFW, sceneWidth, sceneHeight); //Создаем менеджер игры

        //Включаем фоновую музыку, если она включена в настройках
        if(SettingsGame.sMusicOn){
            ResourceGame.sMainMusicGame.play(true, 0.5f);
        }
    }

    @Override
    public void update() {
        //Обновление в зависимости от текущего состояния игры
        if(gameState == GameState.READY){
            updateStateReady();
        }
        if(gameState == GameState.RUNNING){
            updateStateRunning();
        }
        if(gameState == GameState.PAUSE){
            updateStatePause();
        }
        if(gameState == GameState.GAME_OVER){
            updateStateGameOver();
        }
    }

    @Override
    public void drawing() {
        graphicsFW.clearScene(Color.BLACK); //Очищаем экран

        //Отрисовка в зависимости от текущего состояния игры
        if(gameState == GameState.READY){
            drawingStateReady();
        }
        if(gameState == GameState.RUNNING){
            drawingStateRunning();
        }
        if(gameState == GameState.PAUSE){
            drawingStatePause();
        }
        if(gameState == GameState.GAME_OVER){
            drawingStateGameOver();
        }
    }

    //СОСТОЯНИЕ GAME_OVER
    private void drawingStateGameOver() {
        graphicsFW.clearScene(Color.BLACK); //Очищаем экран

        //Заголовок "ИГРА ОКОНЧЕНА"
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_gameOver),
                250, 300, Color.WHITE, 60, null);

        //Кнопка "ЗАНОВО"
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_restart),
                250, 360, Color.WHITE, 30, null);

        //Кнопка "ВЫЙТИ"
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_exit),
                250, 420, Color.WHITE, 30, null);

        //Отображение пройденной дистанции
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateGameOver_distance) + ":" + gameManager.getPassedDistance(),
                250, 200, Color.WHITE, 30, null);
    }

    private void updateStateGameOver() {
        SettingsGame.addDistance(gameManager.getPassedDistance()); //Сохраняем рекорд

        //Нажатие на "ЗАНОВО" - перезапуск игры
        if(coreGame.getmTouchListenerFW().getTouchUp(250, 360, 100, 35)){
            coreGame.setScene(new GameScene(coreGame));
        }

        //Нажатие на "ВЫЙТИ" - возврат в главное меню
        if(coreGame.getmTouchListenerFW().getTouchUp(250, 420, 100, 35)){
            coreGame.setScene(new MainMenuScene(coreGame));
        }
    }

    //СОСТОЯНИЕ PAUSE
    private void drawingStatePause() {
        coreGame.getmGraphicsFW().drawText("ПАУЗА", 200, 300, Color.GREEN, 50, null);
    }

    private void updateStatePause() {
        //Касание экрана - выход из паузы
        if(coreGame.getmTouchListenerFW().getTouchUp(0, sceneHeight, sceneWidth, sceneHeight)){
            gameState = GameState.RUNNING;
        }
    }

    //СОСТОЯНИЕ RUNNING
    private void drawingStateRunning() {
        graphicsFW.clearScene(Color.BLACK); //Очищаем экран
        gameManager.drawing(graphicsFW); //Рисуем всю игру через GameManager
    }

    private void updateStateRunning() {
        gameManager.update(); //Обновляем игровую логику

        //Если игра окончена, переходим в состояние GAME_OVER
        if(GameManager.gameOver){
            gameState = GameState.GAME_OVER;
        }

        // Нажатие кнопки "Назад" - пауза
        if(coreGame.isPressedKeyBack()){
            gameState = GameState.PAUSE;
            coreGame.setPressedKeyBack(false);
        }
    }

    //СОСТОЯНИЕ READY
    private void drawingStateReady() {
        graphicsFW.clearScene(Color.BLACK); //Очищаем экран
        //Отображение надписи "ПРИГОТОВИТЬСЯ"
        graphicsFW.drawText(coreGame.getString(R.string.txt_gameScene_stateReady_ready), 250, 300, Color.WHITE, 60, null);
    }

    private void updateStateReady() {
        //Касание экрана - начало игры
        if(coreGame.getmTouchListenerFW().getTouchUp(0, sceneHeight, sceneWidth, sceneHeight)){
            gameState = GameState.RUNNING;
        }
    }

    @Override
    public void pause() {
        ResourceGame.sMainMusicGame.stop(); //Останавливаем музыку при паузе
    }

    @Override
    public void resume() {
        //Возобновляем музыку при возврате в игру
        if(SettingsGame.sMusicOn){
            ResourceGame.sMainMusicGame.play(true, 0.5f);
        }
    }

    @Override
    public void dispose() {
        //Освобождение ресурсов (не используется)
    }
}