package strategy;

import model.Snake;
import model.SnakeGame;
import utils.AgentAction;

// stratégie d'un joueur humain : l'action vient du clavier
public class InteractiveStrategy implements Strategy {

    private AgentAction nextAction;

    public void setNextAction(AgentAction action) {
        nextAction = action;
    }

    @Override
    public AgentAction chooseAction(Snake snake, SnakeGame game) {
        // pas de touche ou demi-tour interdit : le serpent continue tout droit
        if (nextAction == null || !game.isLegalMove(snake, nextAction)) {
            return snake.getLastAction();
        }
        return nextAction;
    }
}
