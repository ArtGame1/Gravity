package com.example.my_framework;

public class CollisionDetect {

    //Статические переменные для расчета столкновений
    static double temp;               //Вспомогательная переменная (не используется)
    static double object1Y;          //Координата Y первого объекта

    static double object2X;          //Координата X второго объекта
    static double object2Y;          //Координата Y второго объекта

    static double radiusObject1;     //Радиус первого объекта
    static double radiusObject2;     //Радиус второго объекта

    static double dx;                //Разница координат по X
    static double dy;                //Разница координат по Y

    static double distanceObjects;   //Расстояние между центрами объектов

    //Метод проверки столкновения двух объектов (по круговым хитбоксам)
    public static boolean collisionDetect(ObjectGame object1, ObjectGame object2){
        //Получаем координаты центров объектов
        double object1X = object1.getHitBox().centerX(); //Центр X первого объекта
        object1Y = object1.getHitBox().centerY();        //Центр Y первого объекта

        object2X = object2.getHitBox().centerX();        //Центр X второго объекта
        object2Y = object2.getHitBox().centerY();        //Центр Y второго объекта

        //Получаем радиусы объектов
        radiusObject1 = object1.getRadius();             //Радиус первого объекта
        radiusObject2 = object2.getRadius();             //Радиус второго объекта

        //Вычисляем разницу координат
        dx = object1X - object2X;                        //Разница по X
        dy = object1Y - object2Y;                        //Разница по Y

        //Вычисляем расстояние между центрами по теореме Пифагора
        distanceObjects = Math.sqrt(dx * dx + dy * dy);

        //Столкновение произошло, если расстояние меньше суммы радиусов
        return distanceObjects < (radiusObject1 + radiusObject2);
    }
}