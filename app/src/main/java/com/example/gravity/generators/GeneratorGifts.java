package com.example.gravity.generators;

import com.example.gravity.objects.MainPlayer;
import com.example.gravity.objects.Protector;
import com.example.my_framework.GraphicsGame;
import com.example.my_framework.utilits.UtilTimerDelay;

public class GeneratorGifts {
    private Protector mProtector;
    private UtilTimerDelay timerProtector;
    private int maxScreenY;
    private int maxScreenX;
    private int minScreenY;
    private int minScreenX;
    public GeneratorGifts(int sceneWidth, int sceneHeight, int minScreenY) {
        init(sceneWidth, sceneHeight, minScreenY);
    }

    private void init(int sceneWidth, int sceneHeight, int minScreenY) {
        this.maxScreenX = sceneWidth;
        this.maxScreenY = sceneHeight;
        this.minScreenY = minScreenY;
        this.minScreenX = 0;
        mProtector = new Protector(maxScreenX,maxScreenY,minScreenY);
        timerProtector = new UtilTimerDelay();
        timerProtector.startTimer();
    }

    public void update(double speedPlayer) {
        if(timerProtector.timerDelay(8)&&(!MainPlayer.isShieldsOn())){
            mProtector.update(speedPlayer);
            if(mProtector.getX()<minScreenX){
                mProtector =null;
                mProtector = new Protector(maxScreenX,maxScreenY,minScreenY);
                timerProtector.startTimer();
            }
        }
    }

    public void drawing(GraphicsGame graphicsFW){
        mProtector.drawing(graphicsFW);
    }

    public Protector getmProtector() {
        return mProtector;
    }

    public void hitProtectorWithPlayer(){
        mProtector =null;
        mProtector = new Protector(maxScreenX,maxScreenY,minScreenY);
        timerProtector.startTimer();
    }
}
