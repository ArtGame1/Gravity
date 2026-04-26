package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.gravity.interfaces.TaskCompleteListener;
import com.example.gravity.tasks.LoaderTask;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class LoaderResourceScene extends SceneGame implements TaskCompleteListener {

    private static int mProgressLoader; //Хранит текущее значение прогресса загрузки (от 0 до 100)

    public LoaderResourceScene(CoreGame coreGame) {
        super(coreGame);
        mProgressLoader = 0; //Инициализация прогресса
        LoaderTask loaderTask = new LoaderTask(coreGame,this); //Создание и запуск задачи загрузки
        loaderTask.execute();
    }

    @Override
    public void dispose() {
        //Освобождение ресурсов
    }

    @Override
    public void resume() {
        //Возобновление сцены
    }

    @Override
    public void pause() {
        //Приостановка сцены
    }

    private int animatedProgress = 0; //Плавный прогресс
    private long lastUpdate = 0; //Время последнего обновления анимации

    @Override
    public void drawing() {
        coreGame.getmGraphicsFW().clearScene(Color.BLACK);

        int screenWidth = coreGame.getmGraphicsFW().getWidthFrameBuffer(); //Получение ширины экрана
        int screenHeight = coreGame.getmGraphicsFW().getHeightFrameBuffer(); //Получение высоты экрана

        //ТЕКСТ "ПОДОЖДИТЕ..."
        String loadingText = coreGame.getString(R.string.loading); //Получение текста загрузки из ресурсов

        //Динамический размер шрифта
        int textSize = screenHeight / 8;
        int textWidth = coreGame.getmGraphicsFW().measureText(loadingText, textSize, null); //Точное измерение ширины текста

        //Уменьшаем, если не помещается
        while (textWidth > screenWidth - 60 && textSize > 20) {
            textSize -= 5;
            textWidth = coreGame.getmGraphicsFW().measureText(loadingText, textSize, null);
        }

        //Центрируем текст
        int textX = (screenWidth - textWidth) / 2;
        int textY = screenHeight / 2 - 50; //Немного выше, чтобы не пересекался с прогресс-баром

        //Рисуем текст
        coreGame.getmGraphicsFW().drawText(loadingText, textX, textY, Color.GREEN, textSize, null);

        //ПЛАВНЫЙ ПРОГРЕСС
        long currentTime = System.currentTimeMillis(); //Текущее время
        if (currentTime - lastUpdate > 16) { // ~60 FPS (обновление каждые 16 мс)
            lastUpdate = currentTime;
            if (animatedProgress < mProgressLoader) { //Если анимация отстает от реального прогресса
                animatedProgress += 2; //Скорость заполнения (плавное увеличение)
                if (animatedProgress > mProgressLoader) { //Не перескакиваем реальный прогресс
                    animatedProgress = mProgressLoader;
                }
            }
        }

        //ПРОГРЕСС-БАР
        int progressBarY = screenHeight - 50;

        //Фон прогресс-бара (серый)
        coreGame.getmGraphicsFW().drawLine(0, progressBarY, screenWidth, progressBarY, Color.DKGRAY);

        //Зеленая полоска прогресса
        int progressInPixels = (animatedProgress * screenWidth) / 100;
        coreGame.getmGraphicsFW().drawLine(0, progressBarY, progressInPixels, progressBarY, Color.GREEN);

        //ПРОЦЕНТЫ
        String percentText = animatedProgress + "%"; //Формируем строку с процентами
        int percentWidth = coreGame.getmGraphicsFW().measureText(percentText, 25, null); //Измеряем ширину текста процентов
        coreGame.getmGraphicsFW().drawText(percentText, //Рисуем проценты в правом углу
                screenWidth - percentWidth - 20, //Отступ справа
                progressBarY - 15, //Немного выше полоски
                Color.YELLOW, 25, null); //Желтым цветом, размер 25
    }

//    @Override
//    public void drawing() {
//        coreGame.getmGraphicsFW().clearScene(Color.BLACK);
//
//        //Исправлено: правильные названия методов
//        int screenWidth = coreGame.getmGraphicsFW().getWidthFrameBuffer();
//        int screenHeight = coreGame.getmGraphicsFW().getHeightFrameBuffer();
//
//        String loadingText = coreGame.getString(R.string.loading);
//
//        //Динамический размер шрифта (10% от высоты экрана)
//        int textSize = screenHeight / 6;
//
//        //Приблизительный расчет ширины текста
//        int textWidth = coreGame.getmGraphicsFW().measureText(loadingText, textSize, null);
//
//        //Проверка: если текст выходит за пределы - уменьшаем шрифт
//        while (textWidth > screenWidth - 60 && textSize > 20) {
//            textSize -= 5;
//            textWidth = coreGame.getmGraphicsFW().measureText(loadingText, textSize, null);
//        }
//
//        //Центрируем текст
//        int textX = (screenWidth - textWidth) / 2;
//        int textY = screenHeight / 2;
//
//        //Рисуем текст
//        coreGame.getmGraphicsFW().drawText(loadingText, textX, textY, Color.GREEN, textSize, null);
//
//        //Прогресс-бар (теперь он тоже вписан в экран)
//        int progressBarY = screenHeight - 50;
//        int progressBarMax = screenWidth;
//
//        coreGame.getmGraphicsFW().drawLine(0, progressBarY, mProgressLoader, progressBarY, Color.GREEN);
//    }

    @Override
    public void update() {
        //Обновление логики сцены
    }

    @Override
    public void onComplete() {
        coreGame.setScene(new MainMenuScene(coreGame)); //Загрузка завершена - переходим в главное меню
    }

    public static void setProgressLoader(int progressLoader) {
        LoaderResourceScene.mProgressLoader = progressLoader; //Установка текущего прогресса из LoaderTask
    }
}
