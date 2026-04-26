package com.example.my_framework.utilits;

import java.util.Random;

public class UtilRandomFW {

    //Генерация случайного числа от 0 до указанного числа (не включая)
    public static int getCasualNumber(int number){
        Random random = new Random(); //Создаем объект Random
        int casualNumber;
        casualNumber = random.nextInt(number); // Получаем случайное число от 0 до number-1
        return casualNumber; //Возвращаем результат
    }

    //Генерация случайного числа в диапазоне от minNumber до maxNumber (включительно)
    public static int getGap(int minNumber, int maxNumber) {
        int gap = 0;
        //Формула: (случайное число от 0 до (maxNumber-minNumber)) + minNumber
        gap = (int) ((Math.random() * ++maxNumber) + minNumber);
        return gap; //Возвращаем результат
    }
}