package com.example.gravity.scenes;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.gravity.utilits.SettingsGame;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class TopDistance extends SceneGame {

    private String[] mNumbers = new String[5];

    public TopDistance(CoreGame coreFW) {
        super(coreFW);
        for (int i = 0; i < 5; i++){
            this.mNumbers[i] = " " + (i + 1) + "." + SettingsGame.mDistance[i];
        }
    }

    @Override
    public void update() {
        if(coreGame.getmTouchListenerFW().getTouchUp(0,sceneHeight,sceneWidth,sceneHeight)){
            coreGame.setScene(new MainMenuScene(coreGame));
        }
    }

    @Override
    public void drawing() {
        graphicsFW.drawText(coreGame.getString(R.string.txt_top_distance),120,200, Color.WHITE,40,null);
        graphicsFW.drawText(String.valueOf(mNumbers[0]),120,250,Color.GREEN,35,null);
        graphicsFW.drawText(String.valueOf(mNumbers[1]),120,300,Color.GREEN,35,null);
        graphicsFW.drawText(String.valueOf(mNumbers[2]),120,350,Color.GREEN,35,null);
        graphicsFW.drawText(String.valueOf(mNumbers[3]),120,400,Color.GREEN,35,null);
        graphicsFW.drawText(String.valueOf(mNumbers[4]),120,450,Color.GREEN,35,null);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {
        graphicsFW.clearScene(Color.BLACK);
    }

    @Override
    public void dispose() {

    }
}
