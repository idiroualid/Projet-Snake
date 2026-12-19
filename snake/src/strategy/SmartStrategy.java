package strategy;

import java.util.ArrayList;
import java.util.Random;

import model.Snake;
import model.SnakeGame;
import utils.AgentAction;
import utils.FeaturesItem;
import utils.ItemType;
import utils.Position;

// IA simple : évite les dangers et va vers la pomme la plus proche
public class SmartStrategy implements Strategy {

    private Random random = new Random();

    @Override
    public AgentAction chooseAction(Snake snake, SnakeGame game) {
        ArrayList<AgentAction> safeActions = new ArrayList<>();
        AgentAction best = null;
        int bestDistance = Integer.MAX_VALUE;

        for (AgentAction action : AgentAction.values()) {
            if (!game.isLegalMove(snake, action)) {
                continue;
            }
            Position next = game.nextPosition(snake, action);
            if (!game.isSafe(snake, next)) {
                continue;
            }
            safeActions.add(action);

            // malade : inutile de chercher les pommes
            if (!snake.isSick()) {
                int d = distanceToNearestApple(next, game);
                if (d < bestDistance) {
                    bestDistance = d;
                    best = action;
                }
            }
        }

        if (best != null) {
            return best;
        }
        // aucune pomme : déplacement aléatoire parmi les cases sûres
        if (!safeActions.isEmpty()) {
            return safeActions.get(random.nextInt(safeActions.size()));
        }
        return snake.getLastAction();
    }

    // distance de Manhattan jusqu'à la pomme la plus proche
    private int distanceToNearestApple(Position p, SnakeGame game) {
        int min = Integer.MAX_VALUE;
        for (FeaturesItem item : game.getItems()) {
            if (item.getItemType() == ItemType.APPLE) {
                int dx = Math.abs(item.getX() - p.getX());
                int dy = Math.abs(item.getY() - p.getY());
                min = Math.min(min, dx + dy);
            }
        }
        return min;
    }
}
