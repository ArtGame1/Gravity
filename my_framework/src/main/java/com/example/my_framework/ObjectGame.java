package com.example.my_framework;

import android.graphics.Rect;

public abstract class ObjectGame {

    // Границы экрана для игрового объекта
    protected int maxScreenX; // Максимальная координата X (правая граница)
    protected int maxScreenY; // Максимальная координата Y (верхняя граница)
    protected int minScreenX; // Минимальная координата X (левая граница)
    protected int minScreenY; // Минимальная координата Y (нижняя граница)

    // Позиция объекта на экране
    protected int x; // Координата X
    protected int y; // Координата Y

    protected double speed; // Скорость движения объекта

    protected Rect hitBox; // Прямоугольник для определения столкновений
    protected double radius; // Радиус для кругового определения столкновений

    // Геттеры и сеттеры для всех полей
    public int getMinScreenY() {
        return minScreenY;
    }

    public void setMinScreenY(int minScreenY) {
        this.minScreenY = minScreenY;
    }

    public int getMaxScreenY() {
        return maxScreenY;
    }

    public void setMaxScreenY(int maxScreenY) {
        this.maxScreenY = maxScreenY;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public Rect getHitBox() {
        return hitBox;
    }

    public void setHitBox(Rect hitBox) {
        this.hitBox = hitBox;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getMinScreenX() {
        return minScreenX;
    }

    public void setMinScreenX(int minScreenX) {
        this.minScreenX = minScreenX;
    }

    public int getMaxScreenX() {
        return maxScreenX;
    }

    public void setMaxScreenX(int maxScreenX) {
        this.maxScreenX = maxScreenX;
    }
}