package com.example.gravity.generators;

import com.example.gravity.objects.Enemy;
import com.example.my_framework.GraphicsGame;

import java.util.ArrayList;

public class GeneratorEnemy {
    private int mMaxScreenY; //Максимальная координата Y экрана
    private int maxScreenX; //Максимальная координата X экрана
    private int minScreenY; //Минимальная координата Y (нижняя граница)

    public ArrayList<Enemy> enemyArrayList; //Список всех врагов на экране

    public GeneratorEnemy(int sceneWidth, int sceneHeight, int minScreenY) {
        this.maxScreenX = sceneWidth; //Сохраняем ширину экрана
        this.mMaxScreenY = sceneHeight; //Сохраняем высоту экрана
        this.minScreenY = minScreenY; //Сохраняем нижнюю границу
        enemyArrayList = new ArrayList<>(); //Создаем список врагов
    }

    public void update(double speedPlayer){
        //Если врагов меньше 6, добавляем нового врага
        if(enemyArrayList.size() < 6){
            addEnemy(1); // Добавляем одного врага
        }

        //Обновляем позиции всех врагов
        for(int i = 0; i < enemyArrayList.size(); i++){
            enemyArrayList.get(i).update(speedPlayer);
        }
    }

    private void addEnemy(int amountEnemy) {
        //Добавляем указанное количество врагов
        for(int i = 0; i < amountEnemy; i++){
            enemyArrayList.add(new Enemy(maxScreenX, mMaxScreenY, minScreenY, 1));
        }
    }

    public void drawing(GraphicsGame graphicsFW){
        //Рисуем всех врагов
        for(int i = 0; i < enemyArrayList.size(); i++){
            enemyArrayList.get(i).drawing(graphicsFW);
        }
    }

    public void hitPlayer(Enemy enemy){
        //Удаляем врага, с которым столкнулся игрок
        for(int i = 0; i < enemyArrayList.size(); i++){
            enemyArrayList.remove(enemy); // Удаляем врага из списка
        }
    }
}