package strategy;

import java.util.ArrayList;
import java.util.Random;

import model.Snake;
import model.SnakeGame;
import utils.AgentAction;

public class RandomStrategy implements Strategy {

    private Random random = new Random();

    @Override
    public AgentAction chooseAction(Snake snake, SnakeGame game) {
        ArrayList<AgentAction> legalActions = new ArrayList<>();
        for (AgentAction action : AgentAction.values()) {
            if (game.isLegalMove(snake, action)) {
                legalActions.add(action);
            }
        }
        if (legalActions.isEmpty()) {
            return snake.getLastAction();
        }
        return legalActions.get(random.nextInt(legalActions.size()));
    }
}