package com.seistv.view;

import com.seistv.controller.KeyHandler;
import com.seistv.models.Fruit;
import com.seistv.models.GameState;
import com.seistv.models.Snake;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    // Screen Configuration
    private final int SCREEN_WIDTH = 800;
    private final int SCREEN_HEIGHT = 600;
    private final int UNIT_SIZE = 25;
    private final int FPS = 60;

    // Game Settings
    private final int DEFAULT_BODY_LENGTH = 3;
    private int snakeSpeed = 10;
    private int fruitEaten = 0;
    public GameState gameState = GameState.MENU;

    // Generate the objects of the game
    Snake snake;
    Fruit fruit;
    KeyHandler keyHandler;
    Thread gameThread;
    boolean running = false;
    boolean isDifficultyChanged = false;

    public GamePanel() {
        createObjects();
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        startGame();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / FPS;
        double deltaTime = 0;
        double moveInterval = 1000000000 / snakeSpeed;
        double moveTimer = 0;
        long lastTime = System.nanoTime();
        long now;

        while (running) {
            now = System.nanoTime();
            double elapsed = now - lastTime;
            deltaTime += elapsed / drawInterval;
            moveTimer += elapsed;
            lastTime = now;

            if (isDifficultyChanged) {
                moveInterval = 1000000000 / snakeSpeed;
                isDifficultyChanged = false;
            }

            // Handle movement properly
            while (moveTimer >= moveInterval) {
                update();
                moveTimer -= moveInterval;
            }

            // Handle rendering properly
            while (deltaTime >= 1) {
                repaint();
                deltaTime--;
            }

            // Prevent CPU overuse
            try {
                Thread.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void update() {
        if (gameState == GameState.PLAYING) {
            snake.move();
        }

        if (fruit.isFruitEaten()) {
            if (fruit.getFruitColor() == Color.RED) {
                fruitEaten++;
            } else if (fruit.getFruitColor() == Color.PINK) {
                fruitEaten+=3;
            } else {
                fruitEaten+=5;
            }

            if (fruitEaten >= 70 && snakeSpeed != 20) {
                snakeSpeed = 20;
                isDifficultyChanged = true;
            } else if (fruitEaten >= 30 && snakeSpeed != 15) {
                snakeSpeed = 15;
                isDifficultyChanged = true;
            }

            fruit.respawn();
            snake.setGrow(true);
        }

        if (snake.checkCollision()) {
            gameState = GameState.GAME_OVER;
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        draw(g2);
    }

    public void startGame() {
        gameThread = new Thread(this);
        running = true;
        gameThread.start();
        fruit.respawn();
    }

    public void draw(Graphics2D g2) {
        if (running) {
            if (gameState == GameState.PLAYING) {
                snake.draw(g2);
                fruit.draw(g2);
                displayScoreText(g2);
            } else if (gameState == GameState.MENU) {
                showGameInstructions(g2);
            } else {
                gameOver(g2);
            }
        }
    }

    public void gameOver(Graphics2D g2) {
        //Game Over text
        g2.setBackground(Color.black);
        g2.setColor(Color.red);
        g2.setFont(new Font("Ink Free", Font.BOLD, 75));
        FontMetrics fm = getFontMetrics(g2.getFont());
        g2.drawString("Game Over", (SCREEN_WIDTH - fm.stringWidth("Game Over")) / 2, (SCREEN_HEIGHT / 2) - UNIT_SIZE);

        //Score Text
        displayScoreText(g2);

        // Play again text
        g2.setColor(Color.white);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        fm = getFontMetrics(g2.getFont());
        String controlText2 = "Press SPACE BAR to play again!";
        g2.drawString(controlText2, (SCREEN_WIDTH - fm.stringWidth(controlText2)) / 2, (SCREEN_HEIGHT / 2) + UNIT_SIZE * 2);
    }

    public void showGameInstructions(Graphics2D g2) {
        // Game Title text
        g2.setBackground(Color.black);
        g2.setColor(Color.green);
        g2.setFont(new Font("Arial", Font.BOLD, 80));
        FontMetrics fm = getFontMetrics(g2.getFont());
        g2.drawString("SnakeZ", (SCREEN_WIDTH - fm.stringWidth("SnakeZ")) / 2, (SCREEN_HEIGHT / 2) - UNIT_SIZE * 2);

        // Instructions text
        g2.setColor(Color.white);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        fm = getFontMetrics(g2.getFont());
        String controlText1 = "Use W-A-S-D or ARROW KEYS for direction control.";
        g2.drawString(controlText1, (SCREEN_WIDTH - fm.stringWidth(controlText1)) / 2, (SCREEN_HEIGHT / 2));
        String controlText2 = "Press SPACE BAR to play!";
        g2.drawString(controlText2, (SCREEN_WIDTH - fm.stringWidth(controlText2)) / 2, (SCREEN_HEIGHT / 2) + UNIT_SIZE);
    }

    public void resetGame() {
        createObjects();
        fruit.respawn();
        snakeSpeed = 10;
        fruitEaten = 0;
        isDifficultyChanged = true;
        gameState = GameState.PLAYING;
    }

    private void displayScoreText(Graphics2D g2) {
        // Score Display
        g2.setColor(Color.yellow);
        g2.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = getFontMetrics(g2.getFont());
        g2.drawString("Score: " + fruitEaten, (SCREEN_WIDTH - fm.stringWidth("Score: " + fruitEaten)) / 2, g2.getFont().getSize());
    }

    private void createObjects() {
        snake = new Snake(UNIT_SIZE, DEFAULT_BODY_LENGTH, SCREEN_WIDTH, SCREEN_HEIGHT);
        fruit = new Fruit(this.snake, UNIT_SIZE, SCREEN_WIDTH, SCREEN_HEIGHT);
        removeKeyListener(this.keyHandler);
        keyHandler = new KeyHandler(this.snake, this);
        addKeyListener(this.keyHandler);
    }
}
