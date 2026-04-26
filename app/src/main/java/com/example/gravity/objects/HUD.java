package com.example.gravity.objects;

import android.graphics.Color;

import com.example.gravity.R;
import com.example.my_framework.CoreGame;
import com.example.my_framework.GraphicsGame;

public class HUD {
    private int passedDistance; //Пройденная дистанция (очки)
    private int currentSpeedPlayer; //Текущая скорость игрока
    private int currentShieldsPlayer; //Текущее количество щитов игрока

    CoreGame coreFW; //Ссылка на игровой движок

    private final int HEIGHT_HUD = 50; //Высота панели HUD в пикселях

    public HUD(CoreGame core) {
        this.coreFW = core; //Сохраняем ссылку на движок
    }

    public void update(int passedDistance, int currentSpeedPlayer, int currentShieldsPlayer){
        this.passedDistance = passedDistance; //Обновляем дистанцию
        this.currentSpeedPlayer = currentSpeedPlayer; //Обновляем скорость
        this.currentShieldsPlayer = currentShieldsPlayer; //Обновляем количество щитов
    }

    public void drawing(GraphicsGame graphicsFW){
        //Рисуем разделительную линию между HUD и игровым полем
        graphicsFW.drawLine(0, HEIGHT_HUD, graphicsFW.getWidthFrameBuffer(), HEIGHT_HUD, Color.WHITE);

        //Отображаем пройденную дистанцию (очки)
        graphicsFW.drawText(coreFW.getString(R.string.txt_hud_passedDistance) + ":" + passedDistance,
                10, 30, Color.GREEN, 25, null);

        //Отображаем текущую скорость игрока
        graphicsFW.drawText(coreFW.getString(R.string.txt_hud_currentSpeedPlayer) + ":" + currentSpeedPlayer,
                350, 30, Color.GREEN, 25, null);

        //Отображаем количество щитов
        graphicsFW.drawText(coreFW.getString(R.string.txt_hud_currentShieldsPlayer) + ":" + currentShieldsPlayer,
                650, 30, Color.GREEN, 25, null);
    }

    public int getHEIGHT_HUD() {
        return HEIGHT_HUD; //Возвращаем высоту панели HUD
    }
}