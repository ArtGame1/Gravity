package com.example.my_framework;

public abstract class SceneGame {
    public CoreGame coreGame;
    public int sceneWidth;
    public int sceneHeight;
    public GraphicsGame graphicsFW;

    public SceneGame(CoreGame coreGame){
        this.coreGame = coreGame;
        sceneWidth= coreGame.getmGraphicsFW().getWidthFrameBuffer();
        sceneHeight= coreGame.getmGraphicsFW().getHeightFrameBuffer();
        graphicsFW= coreGame.getmGraphicsFW();
    }
    public abstract void update();
    public abstract void drawing();
    public abstract void pause();
    public abstract void resume();
    public abstract void dispose();
}
