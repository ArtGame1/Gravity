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

    private CoreGame mCoreGame;
    private TaskCompleteListener mTaskCompleteListener;

    public LoaderTask(CoreGame coreGame, TaskCompleteListener taskCompleteListener) {
        mCoreGame = coreGame;
        mTaskCompleteListener = taskCompleteListener;
    }

    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        LoaderResourceScene.setProgressLoader(values[0]);
    }

    @Override
    protected Void doInBackground(Void... voids) {
        loaderAssets();
        return null;
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        mTaskCompleteListener.onComplete();
    }

    private void loaderAssets(){
        loadTexture(mCoreGame.getmGraphicsFW());
        publishProgress(100);
        loadSpritePlayer(mCoreGame.getmGraphicsFW());
        publishProgress(300);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        loadSpriteEnemy(mCoreGame.getmGraphicsFW());
        publishProgress(500);
        loadOther(mCoreGame.getmGraphicsFW());
        publishProgress(600);
        loadAudio(mCoreGame);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        loadSpritePlayerShieldsOn(mCoreGame.getmGraphicsFW());
        publishProgress(700);
        loadGifts(mCoreGame.getmGraphicsFW());
        publishProgress(800);
    }

    private void loadGifts(GraphicsGame graphicsFW){
        //Метод загружает подарки
        ResourceGame.sSpriteProtector = new ArrayList<>();
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                256,192,32,32));
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                288,192,32,32));
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                320,192,32,32));
        ResourceGame.sSpriteProtector.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                352,192,32,32));
    }

    private void loadSpritePlayerShieldsOn(GraphicsGame graphicsFW) {
        ResourceGame.sSpritePlayerShieldsOn = new ArrayList<>();
        ResourceGame.sSpritePlayerShieldsOnBoost = new ArrayList<>();
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                0,128,64,64));
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                64,128,64,64));
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                128,128,64,64));
        ResourceGame.sSpritePlayerShieldsOn.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                192,128,64,64));


        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                0,192,64,64));
        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                64,192,64,64));
        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                128,192,64,64));
        ResourceGame.sSpritePlayerShieldsOnBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                192,192,64,64));
    }

    private void loadAudio(CoreGame coreFW) {
        ResourceGame.sMainMusicGame = coreFW.getmAudioGame().newMusic("music.mp3");
        ResourceGame.sSoundHit = coreFW.getmAudioGame().newSound("hit.ogg");
        ResourceGame.sSoundExplode = coreFW.getmAudioGame().newSound("explode.ogg");
        ResourceGame.sSoundTouch = coreFW.getmAudioGame().newSound("touch.ogg");
    }

    private void loadOther(GraphicsGame graphicsFW) {
        ResourceGame.sShieldHitEnemy = graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                0,128,64,64);
        SettingsGame.loadSettings(mCoreGame);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            ResourceGame.mainMenuFont = mCoreGame.getResources().getFont(R.font.russo_one);
        } else {
            ResourceGame.mainMenuFont = ResourcesCompat.getFont(mCoreGame.getApplicationContext(),R.font.russo_one);
        }
    }

    private void loadSpriteEnemy(GraphicsGame graphicsFW) {
        ResourceGame.sSpriteEnemy = new ArrayList<>();
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 256,0,
                64,64));
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 320,0,
                64,64));
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 384,0,
                64,64));
        ResourceGame.sSpriteEnemy.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 448,0,
                64,64));
    }

    private void loadSpritePlayer(GraphicsGame graphicsFW){
        ResourceGame.sSpritePlayer = new ArrayList<>();
        ResourceGame.sSpritePlayerBoost = new ArrayList<>();
        ResourceGame.sSpriteExplosionPlayer = new ArrayList<>();
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                256,256, 64,64));
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                320,256, 64,64));
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                384,256, 64,64));
        ResourceGame.sSpriteExplosionPlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas,
                448,256, 64,64));



        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 0,0,
                64,64));
        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 64,0,
                64,64));
        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 128,0,
                64,64));
        ResourceGame.sSpritePlayer.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 192,0,
                64,64));



        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 0,64,
                64,64));
        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 64,64,
                64,64));
        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 128,64,
                64,64));
        ResourceGame.sSpritePlayerBoost.add(graphicsFW.newSprite(ResourceGame.sTextureAtlas, 192,64,
                64,64));
    }

    private void loadTexture(GraphicsGame graphicsFW) {
        ResourceGame.sTextureAtlas = graphicsFW.newTexture("texture_atlas.png");
    }
}
