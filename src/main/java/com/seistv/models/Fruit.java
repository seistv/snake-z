package com.seistv.models;

import java.awt.*;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Fruit {

    private final Snake snake;
    private final Point fruitCoordinates = new Point(0, 0);
    private final Random random = new Random();
    private final int unitSize;
    private final int screenWidth;
    private final int screenHeight;
    private Color fruitColor = Color.BLACK;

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
        switch (getRandomFruitType()) {
            case RED_APPLE -> fruitColor = Color.RED;
            case PINK_BERRY -> fruitColor = Color.PINK;
            default -> fruitColor = Color.MAGENTA;
        };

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
        g2.setColor(fruitColor);
        g2.fillOval(fruitCoordinates.x, fruitCoordinates.y, unitSize, unitSize);
    }

    public Color getFruitColor() {
        return fruitColor;
    }

    private FruitType getRandomFruitType() {
        double r = ThreadLocalRandom.current().nextDouble();
        double cumulative = 0;

        for (FruitType f : FruitType.values()) {
            cumulative += f.weight;
            if (r < cumulative) {
                return f;
            }
        }
        return FruitType.values()[FruitType.values().length - 1];
    }
}
