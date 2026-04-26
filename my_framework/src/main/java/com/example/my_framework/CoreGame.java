package com.example.my_framework;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Display;
import android.view.KeyEvent;
import android.view.WindowManager;

import androidx.annotation.Nullable;

public class CoreGame extends androidx.appcompat.app.AppCompatActivity {

    //Константы разрешения буфера кадра
    private final float FRAME_BUFFER_WIDTH = 800;  //Ширина буфера кадра
    private final float FRAME_BUFFER_HEIGHT = 600; //Высота буфера кадра

    //Основные компоненты игрового движка
    private LoopGame mLoopGame;              //Игровой цикл
    private GraphicsGame mGraphicsFW;        //Графический движок
    private TouchListenerGame mTouchListenerFW; //Обработчик касаний

    private AudioGame mAudioGame;            //Аудио движок
    private Display mDisplay;                //Дисплей устройства
    private Point mSizeDisplay;              //Размеры дисплея
    private Bitmap mFrameBuffer;             //Буфер кадра для рисования
    private SceneGame mSceneGame;            //Текущая сцена
    private float mSceneWidth;               //Ширина сцены (масштаб)
    private float mSceneHeight;              //Высота сцены (масштаб)
    private SharedPreferences mSharedPreferences; //Хранилище настроек
    private boolean stateOnPause;            //Флаг состояния паузы
    private boolean stateOnResume;           //Флаг состояния возобновления
    private final String SETTINGS = "settings"; //Имя файла настроек
    private boolean mIsPressedKeyBack;       //Флаг нажатия кнопки "Назад"

    //endregion

    //Возвращает объект SharedPreferences для работы с настройками
    public SharedPreferences getmSharedPreferences(){
        return mSharedPreferences;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON); //Экран не гаснет
        init(); //Инициализация движка
        setContentView(mLoopGame); //Установка игрового вью
    }

    //Инициализация всех компонентов игры
    public void init(){
        mSharedPreferences = getSharedPreferences(SETTINGS, MODE_PRIVATE); //Настройки
        mSizeDisplay = new Point();
        mDisplay = getWindowManager().getDefaultDisplay();
        mDisplay.getSize(mSizeDisplay); //Получаем размер экрана
        mFrameBuffer = Bitmap.createBitmap((int)FRAME_BUFFER_WIDTH, (int)FRAME_BUFFER_HEIGHT, Bitmap.Config.ARGB_8888); //Создаем буфер
        mSceneWidth = FRAME_BUFFER_WIDTH / mSizeDisplay.x; //Масштаб по X
        mSceneHeight = FRAME_BUFFER_HEIGHT / mSizeDisplay.y; //Масштаб по Y
        mAudioGame = new AudioGame(this); //Инициализация аудио
        mLoopGame = new LoopGame(this, mFrameBuffer); //Игровой цикл
        mGraphicsFW = new GraphicsGame(getAssets(), mFrameBuffer); //Графика
        mTouchListenerFW = new TouchListenerGame(mLoopGame, mSceneWidth, mSceneHeight); //Обработка касаний
        mSceneGame = getStartScene(); //Получаем стартовую сцену
        mIsPressedKeyBack = false; //Сбрасываем флаг нажатия "Назад"

        stateOnPause = false;
        stateOnResume = false;
        setContentView(mLoopGame);
    }

    public CoreGame() {
        //Пустой конструктор
    }

    //Возвращает аудио движок
    public AudioGame getmAudioGame() {
        return mAudioGame;
    }

    //Возобновление игры
    public void onResume(){
        super.onResume();
        mSceneGame.resume(); //Возобновляем текущую сцену
        mLoopGame.startGame(); //Запускаем игровой цикл
    }

    //Пауза игры
    public void onPause(){
        super.onPause();
        mSceneGame.pause(); //Приостанавливаем сцену
        mLoopGame.stopGame(); //Останавливаем игровой цикл
        stateOnPause = true;
        if(isFinishing()){
            mSceneGame.dispose(); //Освобождаем ресурсы при закрытии
        }
    }

    //Обработка нажатия аппаратных кнопок
    public boolean onKeyDown(int keyCode, KeyEvent event){
        if(keyCode == KeyEvent.KEYCODE_BACK){ // Кнопка "Назад"
            mIsPressedKeyBack = true; // Устанавливаем флаг
            return true;
        }
        return false;
    }

    //Проверка нажатия кнопки "Назад"
    public boolean isPressedKeyBack() {
        return mIsPressedKeyBack;
    }

    //Сброс флага нажатия кнопки "Назад"
    public void setPressedKeyBack(boolean mIsPressedKeyBack) {
        this.mIsPressedKeyBack = mIsPressedKeyBack;
    }

    //Возвращает графический движок
    public GraphicsGame getmGraphicsFW(){
        return mGraphicsFW;
    }

    //Возвращает обработчик касаний
    public TouchListenerGame getmTouchListenerFW(){
        return mTouchListenerFW;
    }

    //Смена текущей сцены
    public void setScene(SceneGame sceneFW){
        if(sceneFW == null){
            throw new IllegalArgumentException("Невозможно загрузить сцену");
        }
        this.mSceneGame.pause();   // Пауза текущей сцены
        this.mSceneGame.dispose(); // Освобождение ресурсов текущей сцены
        sceneFW.resume();          // Возобновление новой сцены
        sceneFW.update();          // Обновление новой сцены
        this.mSceneGame = sceneFW; // Устанавливаем новую сцену
    }

    //Возвращает текущую сцену
    public SceneGame getCurrentScene(){
        return mSceneGame;
    }

    //Возвращает стартовую сцену (переопределяется в наследнике)
    public SceneGame getStartScene(){
        return mSceneGame;
    }
}