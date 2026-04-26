package com.example.gravity;

import com.example.gravity.scenes.LoaderResourceScene;
import com.example.my_framework.CoreGame;
import com.example.my_framework.SceneGame;

public class Main extends CoreGame {

    //Метод, возвращающий стартовую сцену при запуске игры
    public SceneGame getStartScene() {
        return new LoaderResourceScene(this); //Возвращаем сцену загрузки ресурсов
    }
}