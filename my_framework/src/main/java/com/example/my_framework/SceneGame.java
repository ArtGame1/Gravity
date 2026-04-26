package com.example.my_framework;

public abstract class SceneGame {

    public CoreGame coreGame; // Ссылка на основной игровой движок
    public int sceneWidth; // Ширина текущей сцены (буфера кадра)
    public int sceneHeight; // Высота текущей сцены (буфера кадра)
    public GraphicsGame graphicsFW; // Графический движок для рисования на сцене

    // Конструктор - принимает CoreGame и инициализирует параметры сцены
    public SceneGame(CoreGame coreGame){
        this.coreGame = coreGame; // Сохраняем ссылку на движок
        sceneWidth = coreGame.getmGraphicsFW().getWidthFrameBuffer(); // Получаем ширину буфера
        sceneHeight = coreGame.getmGraphicsFW().getHeightFrameBuffer(); // Получаем высоту буфера
        graphicsFW = coreGame.getmGraphicsFW(); // Получаем графический движок
    }

    // Абстрактные методы, которые должны быть реализованы в классах-наследниках
    public abstract void update(); // Обновление логики сцены
    public abstract void drawing(); // Отрисовка сцены
    public abstract void pause(); // Пауза сцены
    public abstract void resume(); // Возобновление сцены
    public abstract void dispose(); // Освобождение ресурсов сцены
}