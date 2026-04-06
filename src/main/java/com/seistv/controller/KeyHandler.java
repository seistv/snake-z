package com.seistv.controller;

import com.seistv.models.Direction;
import com.seistv.models.GameState;
import com.seistv.models.Snake;
import com.seistv.view.GamePanel;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    private final Snake snake;
    private final GamePanel gamePanel;

    public KeyHandler(Snake snake,  GamePanel gamePanel) {
        this.snake = snake;
        this.gamePanel = gamePanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP, KeyEvent.VK_W -> snake.setDirection(Direction.UP);
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> snake.setDirection(Direction.DOWN);
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> snake.setDirection(Direction.LEFT);
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> snake.setDirection(Direction.RIGHT);
            case KeyEvent.VK_SPACE -> {
                if (!(gamePanel.gameState == GameState.PLAYING)) {
                    gamePanel.resetGame();
                }
            }
        };
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
