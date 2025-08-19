package com.example.gravity;

import com.example.gravity.scenes.LoaderResourceScene;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class Main extends CoreGame {

    public SceneGame getStartScene() {
        return new LoaderResourceScene(this);
    }
}