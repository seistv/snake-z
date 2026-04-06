package com.seistv.models;

import java.awt.*;
import java.util.Random;

public class Fruit {

    private final Snake snake;
    private final Point fruitCoordinates = new Point(0, 0);
    private final Random random = new Random();;
    private final int unitSize;
    private final int screenWidth;
    private final int screenHeight;


    public Fruit(Snake snake, int unitSize, int screenWidth, int screenHeight) {
        this.snake = snake;
        this.unitSize = unitSize;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
    }

    public boolean isFruitEaten() {
        Point head = snake.getSnake().getFirst();
        return (head.x == fruitCoordinates.x) && (head.y == fruitCoordinates.y);
    }

    public void respawn() {
        boolean onSnake;

        do {
            onSnake = false;
            fruitCoordinates.x = random.nextInt((int)(screenWidth/unitSize))*unitSize;
            fruitCoordinates.y = random.nextInt((int)(screenHeight/unitSize))*unitSize;

            // Check if fruit overlaps snake
            for (Point segment : snake.getSnake()) {
                if (segment.equals(fruitCoordinates)) {
                    onSnake = true;
                    break;
                }
            }
        } while (onSnake);
    }

    public void draw(Graphics2D g2) {
        // Drawing the Apple
        g2.setColor(Color.red);
        g2.fillOval(fruitCoordinates.x, fruitCoordinates.y, unitSize, unitSize);
    }

    public Point getFruitCoordinates() {
        return fruitCoordinates;
    }
}
