package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;

import javax.swing.JFrame;
import javax.swing.JLabel;

import model.Game;
import model.GameObserver;
import model.Snake;
import model.SnakeGame;

public class ViewSnakeGame implements GameObserver {

    private static final int MAX_CELL_SIZE = 40;

    private JFrame jFrame;
    private PanelSnakeGame panel;
    private JLabel scoreLabel;

    public ViewSnakeGame(PanelSnakeGame panel, int sizeX, int sizeY) {
        this.panel = panel;

        jFrame = new JFrame("Snake");

        Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        int cellByWidth = (int) (screen.width * 0.9) / sizeX;
        int cellByHeight = (int) (screen.height * 0.8) / sizeY;
        int cellSize = Math.min(MAX_CELL_SIZE, Math.min(cellByWidth, cellByHeight));

        // bandeau des scores au-dessus du plateau
        scoreLabel = new JLabel(" ", JLabel.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        panel.setPreferredSize(new Dimension(sizeX * cellSize, sizeY * cellSize));
        jFrame.getContentPane().setLayout(new BorderLayout());
        jFrame.getContentPane().add(scoreLabel, BorderLayout.NORTH);
        jFrame.getContentPane().add(panel, BorderLayout.CENTER);
        jFrame.pack();

        jFrame.setLocationRelativeTo(null);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setVisible(true);
    }

    @Override
    public void update(Game game) {
        SnakeGame snakeGame = (SnakeGame) game;
        panel.updateInfoGame(snakeGame.getSnakes(), snakeGame.getItems());
        panel.repaint();
        scoreLabel.setText(scoreText(snakeGame));
    }

    private String scoreText(SnakeGame game) {
        String text = "";
        int i = 1;
        for (Snake snake : game.getAllSnakes()) {
            text += "Snake " + i + " (" + snake.getColorSnake() + ") : " + snake.getScore() + " pts";
            if (!snake.isAlive()) {
                text += " [mort]";
            }
            text += "    ";
            i++;
        }
        if (game.isGameOver()) {
            text += "FIN DE LA PARTIE";
        }
        return text;
    }
}
