package com.example.my_framework;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

import java.io.IOException;
import java.io.InputStream;

public class GraphicsGame {

    private AssetManager assetManagerGame; //Менеджер ресурсов для доступа к файлам из папки assets
    private Bitmap frameBufferGame; //Буфер кадра - область памяти для рисования
    private Canvas canvasGame; //Холст для рисования на буфере кадра
    private Paint paintGame; //Кисть для рисования (цвет, размер шрифта и т.д.)
    private Bitmap textureGame; //Временная переменная для хранения загруженной текстуры

    public GraphicsGame(AssetManager assetManager, Bitmap frameBufferGame) {
        this.assetManagerGame = assetManager; //Сохраняем менеджер ресурсов
        this.frameBufferGame = frameBufferGame; //Сохраняем буфер кадра
        this.canvasGame = new Canvas(frameBufferGame); //Создаем холст для рисования на буфере
        this.paintGame = new Paint(); //Создаем кисть для рисования
    }

    public void clearScene(int colorRGB){
        canvasGame.drawRGB(colorRGB, colorRGB, colorRGB); //Очищаем экран указанным цветом (RGB)
    }

    public void drawPixel(int x, int y, int color){
        paintGame.setColor(color); //Устанавливаем цвет кисти
        canvasGame.drawPoint(x, y, paintGame); //Рисуем один пиксель в координатах (x,y)
    }

    public void drawLine(int startX, int startY, int stopX, int stopY, int color){
        paintGame.setColor(color); //Устанавливаем цвет кисти
        canvasGame.drawLine(startX, startY, stopX, stopY, paintGame); //Рисуем линию от (startX,startY) до (stopX,stopY)
    }

    public void drawText(String text, int x, int y, int color, int sizeText, Typeface font){
        paintGame.setColor(color); //Устанавливаем цвет текста
        paintGame.setTextSize(sizeText); //Устанавливаем размер шрифта
        paintGame.setTypeface(font); //Устанавливаем тип шрифта (может быть null)
        canvasGame.drawText(text, x, y, paintGame); //Рисуем текст в координатах (x,y)
    }

    public void drawTexture(Bitmap textureGame, int x, int y){
        canvasGame.drawBitmap(textureGame, x, y, null); //Рисуем текстуру (Bitmap) в координатах (x,y)
    }

    public int getWidthFrameBuffer(){
        return frameBufferGame.getWidth(); //Возвращаем ширину буфера кадра (ширина экрана)
    }

    public int getHeightFrameBuffer(){
        return frameBufferGame.getHeight(); //Возвращаем высоту буфера кадра (высота экрана)
    }

    public Bitmap newTexture(String fileName) {
        InputStream inputStream = null;
        try {
            inputStream = assetManagerGame.open(fileName); // Открываем файл из папки assets
            textureGame = BitmapFactory.decodeStream(inputStream); // Декодируем файл в Bitmap
            if(textureGame == null){
                throw new RuntimeException("Невозможно загрузить файл" + fileName); //Ошибка если не загрузилось
            }
        } catch (IOException e) {
            throw new RuntimeException("Невозможно загрузить файл" + fileName); //Ошибка при чтении файла
        }
        if(inputStream != null){
            try {
                inputStream.close(); //Закрываем поток
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return textureGame; //Возвращаем загруженную текстуру
    }

    public int measureText(String text, int textSize, Typeface font) {
        paintGame.setTextSize(textSize); //Устанавливаем размер шрифта для измерения
        paintGame.setTypeface(font); //Устанавливаем тип шрифта для измерения
        return (int) paintGame.measureText(text); //Возвращаем точную ширину текста в пикселях
    }

    public Bitmap newSprite(Bitmap textureAtlas, int x, int y, int widthSprite, int heightSprite) {
        Bitmap newSprite = Bitmap.createBitmap(textureAtlas, x, y, widthSprite, heightSprite); //Вырезаем спрайт из текстуры-атласа
        return newSprite; //Возвращаем вырезанный спрайт
    }
}