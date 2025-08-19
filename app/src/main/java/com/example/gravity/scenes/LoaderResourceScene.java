package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.gravity.interfaces.TaskCompleteListener;
import com.example.gravity.tasks.LoaderTask;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class LoaderResourceScene extends SceneGame implements TaskCompleteListener {

    private static int mProgressLoader;

    public LoaderResourceScene(CoreGame coreGame) {
        super(coreGame);
        mProgressLoader = 0;
        LoaderTask loaderTask = new LoaderTask(coreGame,this);
        loaderTask.execute();
    }

    @Override
    public void dispose() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void pause() {

    }

    @Override
    public void drawing() {
        coreGame.getmGraphicsFW().clearScene(Color.BLACK);
        coreGame.getmGraphicsFW().drawText(coreGame.getString(R.string.loading),
                100,100,Color.GREEN,50,null);
        coreGame.getmGraphicsFW().drawLine(0,500, mProgressLoader,500,Color.GREEN);
    }

    @Override
    public void update() {

    }

    @Override
    public void onComplete() {
        coreGame.setScene(new MainMenuScene(coreGame));
    }

    public static void setProgressLoader(int progressLoader) {
        LoaderResourceScene.mProgressLoader = progressLoader;
    }
}
