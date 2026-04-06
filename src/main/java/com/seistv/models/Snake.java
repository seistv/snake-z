package com.seistv.models;

import java.awt.*;
import java.util.LinkedList;

public class Snake {

    private final int unitSize;
    private final int screenWidth;
    private final int screenHeight;
    private final LinkedList<Point> snake;
    private Direction direction;
    private Direction nextDirection;
    private boolean grow;

    public Snake(int unitSize, int defaultSnakeLength, int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.snake = new LinkedList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = this.direction;
        this.unitSize = unitSize;
        this.grow = false;
        for (int i = 0; i < defaultSnakeLength; i++) {
            this.snake.add(new Point((defaultSnakeLength - i) * unitSize, 0));
        }
    }

    public void setDirection(Direction newDirection) {
        if (!direction.isOpposite(newDirection)) {
            nextDirection = newDirection;
        }
    }

    public void move() {
        Point head = snake.getFirst();
        Point newHead = new Point(head);
        direction = nextDirection;

        switch (direction) {
            case UP -> newHead.y-=unitSize;
            case DOWN -> newHead.y+=unitSize;
            case LEFT -> newHead.x-=unitSize;
            case RIGHT -> newHead.x+=unitSize;
        }

        snake.addFirst(newHead);

        if (!grow) {
            snake.removeLast();
        } else {
            grow = false;
        }
    }

    public void draw(Graphics2D g2) {
        // Drawing the Snake
        g2.setBackground(Color.black);
        for (int i = 0; i < snake.size(); i++) {
            Point snakeBody = snake.get(i);

            if (i == 0) g2.setColor(Color.green);
            else g2.setColor(new Color(45, 180, 0));

            g2.fillRect(snakeBody.x, snakeBody.y, unitSize, unitSize);
        }
    }

    public boolean checkCollision() {
        Point head = snake.getFirst();
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                return true;
            }
        }

        return head.x < 0 || head.x >= screenWidth || head.y < 0 || head.y >= screenHeight;
    }

    public LinkedList<Point> getSnake() {
        return snake;
    }

    public void setGrow(boolean grow) {
        this.grow = grow;
    }
}
