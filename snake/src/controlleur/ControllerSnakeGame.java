package controlleur;

import java.awt.KeyboardFocusManager;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import model.InputMap;
import model.SnakeGame;
import strategy.InteractiveStrategy;
import strategy.Strategy;
import utils.AgentAction;
import view.PanelSnakeGame;
import view.ViewCommand;
import view.ViewSnakeGame;

public class ControllerSnakeGame extends Abstractcontroller {

    private ViewSnakeGame viewSnakeGame;
    private ViewCommand viewCommand;

    private InteractiveStrategy player1 = new InteractiveStrategy();
    private InteractiveStrategy player2 = new InteractiveStrategy();

    public ControllerSnakeGame(String layoutPath, int maxTurn, int nbPlayers) {
        super(new SnakeGame(maxTurn, new InputMap(layoutPath)));

        SnakeGame snakeGame = (SnakeGame) game;

        // joueur 1 = premier serpent, joueur 2 = deuxième serpent
        ArrayList<Strategy> strategies = new ArrayList<>();
        if (nbPlayers >= 1) {
            strategies.add(player1);
        }
        if (nbPlayers >= 2) {
            strategies.add(player2);
        }
        snakeGame.setStrategies(strategies);

        game.init();

        PanelSnakeGame panel = new PanelSnakeGame(
                snakeGame.getSizeX(),
                snakeGame.getSizeY(),
                snakeGame.getWalls(),
                snakeGame.getSnakes(),
                snakeGame.getItems()
        );

        viewSnakeGame = new ViewSnakeGame(panel, snakeGame.getSizeX(), snakeGame.getSizeY());
        viewCommand = new ViewCommand(this);

        game.addObserver(viewSnakeGame);
        game.addObserver(viewCommand);
        viewSnakeGame.update(game);

        setSpeed(viewCommand.getSpeedSlider().getValue());

        // écoute le clavier quelle que soit la fenêtre active
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
            if (e.getID() == KeyEvent.KEY_PRESSED) {
                return handleKey(e.getKeyCode());
            }
            return false;
        });
    }

    private boolean handleKey(int key) {
        switch (key) {
            // joueur 1 : flèches
            case KeyEvent.VK_UP:
                player1.setNextAction(AgentAction.MOVE_UP);
                return true;
            case KeyEvent.VK_DOWN:
                player1.setNextAction(AgentAction.MOVE_DOWN);
                return true;
            case KeyEvent.VK_LEFT:
                player1.setNextAction(AgentAction.MOVE_LEFT);
                return true;
            case KeyEvent.VK_RIGHT:
                player1.setNextAction(AgentAction.MOVE_RIGHT);
                return true;
            // joueur 2 : Z Q S D
            case KeyEvent.VK_Z:
                player2.setNextAction(AgentAction.MOVE_UP);
                return true;
            case KeyEvent.VK_S:
                player2.setNextAction(AgentAction.MOVE_DOWN);
                return true;
            case KeyEvent.VK_Q:
                player2.setNextAction(AgentAction.MOVE_LEFT);
                return true;
            case KeyEvent.VK_D:
                player2.setNextAction(AgentAction.MOVE_RIGHT);
                return true;
            default:
                return false;
        }
    }

    @Override
    public void restart() {
        player1.setNextAction(null);
        player2.setNextAction(null);
        super.restart();
    }
}
