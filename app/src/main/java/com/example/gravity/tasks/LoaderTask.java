package com.example.gravity.tasks;

import android.os.AsyncTask;
import android.os.Build;

import androidx.core.content.res.ResourcesCompat;

import com.example.gravity.R;
import com.example.gravity.interfaces.TaskCompleteListener;
import com.example.gravity.scenes.LoaderResourceScene;
import com.example.gravity.utilits.ResourceGame;
import com.example.gravity.utilits.SettingsGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.GraphicsGame;

import java.util.ArrayList;

public class LoaderTask extends AsyncTask<Void,Integer,Void> {

    private CoreGame mCoreGame; //Ссылка на основной игровой движок
    private TaskCompleteListener mTaskCompleteListener; //Слушатель для уведомления о завершении загрузки

    public LoaderTask(CoreGame coreGame, TaskCompleteListener taskCompleteListener) {
        mCoreGame = coreGame; //Сохраняем ссылку на движок
        mTaskCompleteListener = taskCompleteListener; //Сохраняем слушатель
    }

    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        LoaderResourceScene.setProgressLoader(values[0]); //Обновляем прогресс в сцене загрузки
    }

    @Override
    protected Void doInBackground(Void... voids) {
        loaderAssets(); //Выполняем загрузку ресурсов в фоновом потоке
        return null;
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        mTaskCompleteListener.onComplete(); //Уведомляем о завершении загрузки
    }

    private void loaderAssets(){
        long startTime = System.currentTimeMillis(); //Засекаем время начала загрузки

        //Всего этапов загрузки (каждый этап = 15-20%)
        int totalSteps = 0; //Переменная для подсчета этапов (не используется)

        loadTexture(mCoreGame.getmGraphicsFW()); //Загрузка текстурного атласа
        publishProgress(15);  //15% - прогресс после загрузки текстур

        loadSpritePlayer(mCoreGame.getmGraphicsFW()); //Загрузка спрайтов игрока
        publishProgress(30);  //30% - прогресс после загрузки спрайтов игрока

        loadSpriteEnemy(mCoreGame.getmGraphicsFW()); //Загрузка спрайтов врагов
        publishProgress(45);  //45% - прогресс после загрузки спрайтов врагов

        loadOther(mCoreGame.getmGraphicsFW()); //Загрузка прочих ресурсов (шрифты, настройки)
        publishProgress(60);  //60% - прогресс после загрузки прочих ресурсов

        loadAudio(mCoreGame); //Загрузка аудио (музыка и звуки)
        publishProgress(75);  //75% - прогресс после загрузки аудио

        loadSpritePlayerShieldsOn(mCoreGame.getmGraphicsFW()); //Загрузка спрайтов щитов игрока
        publishProgress(90);  //90% - прогресс после загрузки щитов

        loadGifts(mCoreGame.getmGraphicsFW()); //Загрузка спрайтов подарков
        publishProgress(100); //100% - загрузка завершена

        //Минимальное время показа (7 секунд) - для красивой анимации загрузки
        long elapsedTime = System.currentTimeMillis() - startTime; //Сколько реально прошло времени
        long minDisplayTime = 7000; //Минимальное время отображения экрана загрузки - 7 секунд

        if (elapsedTime < minDisplayTime) {
            //Плавное заполнение во время ожидания
            long remainingTime = minDisplayTime - elapsedTime; //Оставшееся время для показа
            long startProgress = 100; //Начальный прогресс (не используется)
            long endProgress = 100; //Конечный прогресс (не используется)

            //Дополнительное плавное заполнение - цикл для удержания экрана загрузки
            for (int i = 0; i < remainingTime / 50; i++) {
                try {
                    Thread.sleep(50); //Задержка 50 мс для имитации плавности
                    //Можно сделать "пульсацию" или оставить 100
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

//    private void loaderAssets(){
//        long startTime = System.currentTimeMillis(); //Засекаем время
//
//        //... вся ваша загрузка ресурсов ...
//        loadTexture(mCoreGame.getmGraphicsFW());
//        publishProgress(100);
//        loadSpritePlayer(mCoreGame.getmGraphicsFW());
//        publishProgress(200);
//        loadSpriteEnemy(mCoreGame.getmGraphicsFW());
//        publishProgress(300);
//        loadOther(mCoreGame.getmGraphicsFW());
//        publishProgress(400);
//        loadAudio(mCoreGame);
//        publishProgress(500);
//        loadSpritePlayerShieldsOn(mCoreGame.getmGraphicsFW());
//        publishProgress(700);
//        loadGifts(mCoreGame.getmGraphicsFW());
//        publishProgress(800);
//
//        //Минимальное время показа экрана загрузки (например, 1 секунда)
//        long elapsedTime = System.currentTimeMillis() - startTime;
//        long minDisplayTime = 3000; //3 секунды
//
//        if (elapsedTime < minDisplayTime) {
//            try {
//                Thread.sleep(minDisplayTime - elapsedTime);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }
//    }

//    private void loaderAssets(){
//        loadTexture(mCoreGame.getmGraphicsFW());
//        publishProgress(100);
//
//        loadSpritePlayer(mCoreGame.getmGraphicsFW());
//        publishProgress(200);
//
//
//        try {
//            Thread.sleep(5000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        loadSpriteEnemy(mCoreGame.getmGraphicsFW());
//        publishProgress(300);
//
//        loadOther(mCoreGame.getmGraphicsFW());
//        publishProgress(400);
//        loadAudio(mCoreGame);
//        publishProgress(500);
//
//        try {
//            Thread.sleep(5000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        loadSpritePlayerShieldsOn(mCoreGame.getmGraphicsFW());
//        publishProgress(700);
//
//        loadGifts(mCoreGame.getmGraphicsFW());
//        publishProgress(800);
//    }

    private void loadGifts(GraphicsGame graphicsFW){
        //Метод загружает подарки (анимация защиты/щита)
        ResourceGame.sSpriteProtector = new ArrayList<>(); //Создаем список для спрайтов защиты
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                256,192,32,32)); //Кадр 1 анимации защиты
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                288,192,32,32)); //Кадр 2
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                320,192,32,32)); //Кадр 3
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                352,192,32,32)); //Кадр 4
    }

    private void loadSpritePlayerShieldsOn(GraphicsGame graphicsFW) {
        ResourceGame.sSpritePlayerShieldsOn = new ArrayList<>(); //Список спрайтов активного щита
        ResourceGame.sSpritePlayerShieldsOnBoost = new ArrayList<>(); //Список спрайтов усиленного щита
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                0,128,64,64)); //Кадр 1 щита
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                64,128,64,64)); //Кадр 2
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                128,128,64,64)); //Кадр 3
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                192,128,64,64)); //Кадр 4

        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                0,192,64,64)); //Кадр 1 усиленного щита
        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                64,192,64,64)); //Кадр 2
        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                128,192,64,64)); //Кадр 3
        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                192,192,64,64)); //Кадр 4
    }

    private void loadAudio(CoreGame coreFW) {
        ResourceGame.sMainMusicGame = coreFW.getmAudioGame().newMusic("music.mp3"); //Загрузка фоновой музыки
        ResourceGame.sSoundHit = coreFW.getmAudioGame().newSound("hit.ogg"); //Загрузка звука попадания
        ResourceGame.sSoundExplode = coreFW.getmAudioGame().newSound("explode.ogg"); //Загрузка звука взрыва
        ResourceGame.sSoundTouch = coreFW.getmAudioGame().newSound("touch.ogg"); //Загрузка звука касания
    }

    private void loadOther(GraphicsGame graphicsFW) {
        ResourceGame.sShieldHitEnemy = graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                0,128,64,64); //Спрайт столкновения щита с врагом
        SettingsGame.loadSettings(mCoreGame); //Загрузка настроек игры

        //Загрузка шрифта в зависимости от версии Android
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            ResourceGame.mainMenuFont = mCoreGame.getResources().getFont(R.font.russo_one); //Для Android 8+
        } else {
            ResourceGame.mainMenuFont = ResourcesCompat.getFont(mCoreGame.getApplicationContext(),R.font.russo_one); //Для старых версий
        }
    }

    private void loadSpriteEnemy(GraphicsGame graphicsFW) {
        ResourceGame.sSpriteEnemy = new ArrayList<>(); //Создаем список для спрайтов врага
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 256,0,
                64,64)); //Кадр 1 анимации врага
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 320,0,
                64,64)); //Кадр 2
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 384,0,
                64,64)); //Кадр 3
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 448,0,
                64,64)); //Кадр 4
    }

    private void loadSpritePlayer(GraphicsGame graphicsFW){
        ResourceGame.sSpritePlayer = new ArrayList<>(); //Список спрайтов игрока
        ResourceGame.sSpritePlayerBoost = new ArrayList<>(); //Список спрайтов усиленного игрока
        ResourceGame.sSpriteExplosionPlayer = new ArrayList<>(); //Список спрайтов взрыва игрока
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                256,256, 64,64)); //Кадр 1 взрыва
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                320,256, 64,64)); //Кадр 2
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                384,256, 64,64)); //Кадр 3
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                448,256, 64,64)); //Кадр 4

        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 0,0,
                64,64)); //Кадр 1 анимации игрока
        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 64,0,
                64,64)); //Кадр 2
        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 128,0,
                64,64)); //Кадр 3
        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 192,0,
                64,64)); //Кадр 4

        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 0,64,
                64,64)); //Кадр 1 усиленного игрока
        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 64,64,
                64,64)); //Кадр 2
        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 128,64,
                64,64)); //Кадр 3
        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 192,64,
                64,64)); //Кадр 4
    }

    private void loadTexture(GraphicsGame graphicsFW) {
        ResourceGame.sTextureAtlas = graphicsFW.newTexture("texture_atlas.png"); //Загрузка основного текстурного атласа
    }
}