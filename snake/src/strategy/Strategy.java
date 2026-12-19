package strategy;

import model.Snake;
import model.SnakeGame;
import utils.AgentAction;

public interface Strategy {
    AgentAction chooseAction(Snake snake, SnakeGame game);
}