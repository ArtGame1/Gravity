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

    private final float FRAME_BUFFER_WIDTH = 800;
    private final float FRAME_BUFFER_HEIGHT = 600;
    private LoopGame mLoopGame;
    private GraphicsGame mGraphicsFW;
    private TouchListenerGame mTouchListenerFW;

    private AudioGame mAudioGame;
    private Display mDisplay;
    private Point mSizeDisplay;
    private Bitmap mFrameBuffer;
    private SceneGame mSceneGame;
    private float mSceneWidth;
    private float mSceneHeight;
    private SharedPreferences mSharedPreferences;
    private boolean stateOnPause;
    private boolean stateOnResume;
    private final String SETTINGS = "settings";
    private boolean mIsPressedKeyBack;


//endregion

    public SharedPreferences getmSharedPreferences(){
        return mSharedPreferences;
    }


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        init();
        setContentView(mLoopGame);
    }

    public void init(){
        mSharedPreferences = getSharedPreferences(SETTINGS, MODE_PRIVATE);
        mSizeDisplay =new Point();
        mDisplay =getWindowManager().getDefaultDisplay();
        mDisplay.getSize(mSizeDisplay);
        mFrameBuffer =Bitmap.createBitmap((int)FRAME_BUFFER_WIDTH, (int)FRAME_BUFFER_HEIGHT,Bitmap.Config.ARGB_8888);
        mSceneWidth = FRAME_BUFFER_WIDTH/ mSizeDisplay.x;
        mSceneHeight = FRAME_BUFFER_HEIGHT/ mSizeDisplay.y;
        mAudioGame = new AudioGame(this);
        mLoopGame = new LoopGame(this, mFrameBuffer);
        mGraphicsFW =new GraphicsGame(getAssets(), mFrameBuffer);
        mTouchListenerFW =new TouchListenerGame(mLoopGame, mSceneWidth, mSceneHeight);
        mSceneGame = getStartScene();
        mIsPressedKeyBack = false;

        stateOnPause=false;
        stateOnResume=false;
        setContentView(mLoopGame);
    }
    public CoreGame() {

    }

    public AudioGame getmAudioGame() {
        return mAudioGame;
    }

    public void onResume(){
        super.onResume();
        mSceneGame.resume();
        mLoopGame.startGame();
    }

    public void onPause(){
        super.onPause();
        mSceneGame.pause();
        mLoopGame.stopGame();
        stateOnPause=true;
        if(isFinishing()){
            mSceneGame.dispose();
        }
    }

    public boolean onKeyDown(int keyCode, KeyEvent event){
        if(keyCode==KeyEvent.KEYCODE_BACK){
            mIsPressedKeyBack = true;
            return true;
        }
        return false;
    }

    public boolean isPressedKeyBack() {
        return mIsPressedKeyBack;
    }

    public void setPressedKeyBack(boolean mIsPressedKeyBack) {
        this.mIsPressedKeyBack = mIsPressedKeyBack;
    }
    public GraphicsGame getmGraphicsFW(){
        return mGraphicsFW;
    }
    public TouchListenerGame getmTouchListenerFW(){
        return mTouchListenerFW;
    }
    public void setScene(SceneGame sceneFW){
        if(sceneFW == null){
            throw new IllegalArgumentException("Невозможно загрузить сцену");
        }
        this.mSceneGame.pause();
        this.mSceneGame.dispose();
        sceneFW.resume();
        sceneFW.update();
        this.mSceneGame =sceneFW;
    }
    public SceneGame getCurrentScene(){
        return mSceneGame;
    }
    public SceneGame getStartScene(){
        return mSceneGame;
    }
}
