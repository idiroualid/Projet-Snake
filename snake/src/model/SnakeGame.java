package model;

import java.util.ArrayList;
import java.util.Random;

import strategy.SmartStrategy;
import strategy.Strategy;
import utils.AgentAction;
import utils.FeaturesItem;
import utils.FeaturesSnake;
import utils.ItemType;
import utils.Position;

public class SnakeGame extends Game {

    private InputMap inputMap;
    private int turnLimit;

    // probabilité qu'un bonus apparaisse quand une pomme est mangée
    private double pItem = 0.5;
    private Random random = new Random();

    private int sizeX;
    private int sizeY;
    private boolean[][] walls;

    private ArrayList<Snake> agents;
    // garde aussi les serpents morts pour afficher leur score
    private ArrayList<Snake> allSnakes;
    private ArrayList<FeaturesItem> items;
    private ArrayList<Strategy> strategies = new ArrayList<>();

    public SnakeGame(int maxTurn, InputMap inputMap) {
        super(maxTurn);
        this.turnLimit = maxTurn;
        this.inputMap = inputMap;
    }

    // stratégies données par le contrôleur (joueurs humains), dans l'ordre des serpents
    public void setStrategies(ArrayList<Strategy> strategies) {
        this.strategies = strategies;
    }

    @Override
    public void initializeGame() {
        sizeX = inputMap.getSizeX();
        sizeY = inputMap.getSizeY();
        walls = inputMap.get_walls();

        agents = new ArrayList<>();
        // les serpents sans stratégie de joueur sont contrôlés par l'IA
        int i = 0;
        for (FeaturesSnake features : inputMap.getStart_snakes()) {
            Strategy strategy = i < strategies.size() ? strategies.get(i) : new SmartStrategy();
            agents.add(SnakeFactory.createSnake(features, strategy));
            i++;
        }
        allSnakes = new ArrayList<>(agents);

        items = new ArrayList<>();
        for (FeaturesItem item : inputMap.getStart_items()) {
            items.add(new FeaturesItem(item.getX(), item.getY(), item.getItemType()));
        }
    }

    @Override
    public void takeTurn() {
        for (Snake snake : agents) {
            AgentAction action = snake.getStrategy().chooseAction(snake, this);
            if (!isLegalMove(snake, action)) {
                action = snake.getLastAction();
            }
            moveAgent(snake, action);
        }

        eliminate();

        for (Snake snake : agents) {
            snake.Status();
        }

        for (Snake snake : new ArrayList<>(agents)) {
            handleItems(snake);
        }
    }

    @Override
    public boolean isGameOver() {
        return agents.isEmpty() || getCurrentTurn() >= turnLimit;
    }

    @Override
    public void gameOver() {
        System.out.println("Fin du jeu Snake au tour " + getCurrentTurn());
        for (Snake snake : allSnakes) {
            System.out.println("Snake " + snake.getColorSnake() + " : " + snake.getScore() + " points");
        }
    }

    private AgentAction opposite(AgentAction action) {
        switch (action) {
            case MOVE_UP:
                return AgentAction.MOVE_DOWN;
            case MOVE_DOWN:
                return AgentAction.MOVE_UP;
            case MOVE_LEFT:
                return AgentAction.MOVE_RIGHT;
            default:
                return AgentAction.MOVE_LEFT;
        }
    }

    // case suivante de la tête, le plateau est un tore
    public Position nextPosition(Snake snake, AgentAction action) {
        int x = snake.getHead().getX();
        int y = snake.getHead().getY();
        switch (action) {
            case MOVE_UP:
                y--;
                break;
            case MOVE_DOWN:
                y++;
                break;
            case MOVE_LEFT:
                x--;
                break;
            case MOVE_RIGHT:
                x++;
                break;
        }
        return new Position((x + sizeX) % sizeX, (y + sizeY) % sizeY);
    }

    // un serpent avec un corps ne peut pas faire demi-tour
    public boolean isLegalMove(Snake snake, AgentAction action) {
        return !(snake.getSize() > 1 && action == opposite(snake.getLastAction()));
    }

    // utilisé par l'IA : case sans mur (sauf si invincible) et sans serpent
    public boolean isSafe(Snake snake, Position p) {
        if (walls[p.getX()][p.getY()] && !snake.isInvincible()) {
            return false;
        }
        for (Snake other : agents) {
            if (other.occupé(p)) {
                return false;
            }
        }
        return true;
    }

    public void moveAgent(Snake snake, AgentAction action) {
        snake.move(nextPosition(snake, action));
        snake.setLastAction(action);
    }

    private void eliminate() {
        ArrayList<Snake> toRemove = new ArrayList<>();

        for (Snake snake : agents) {
            Position head = snake.getHead();

            if (walls[head.getX()][head.getY()] && !snake.isInvincible()) {
                toRemove.add(snake);
            }

            if (snake.hitsOwnBody()) {
                toRemove.add(snake);
            }

            // collision entre deux serpents : le plus grand gagne, égalité = les deux meurent
            for (Snake other : agents) {
                if (other != snake && other.occupé(head)) {
                    if (snake.getSize() >= other.getSize() && !other.isInvincible()) {
                        toRemove.add(other);
                    }
                    if (snake.getSize() <= other.getSize() && !snake.isInvincible()) {
                        toRemove.add(snake);
                    }
                }
            }
        }

        for (Snake snake : toRemove) {
            snake.kill();
        }
        agents.removeAll(toRemove);
    }

    private FeaturesItem itemAt(Position position) {
        for (FeaturesItem item : items) {
            if (item.getX() == position.getX() && item.getY() == position.getY()) {
                return item;
            }
        }
        return null;
    }

    private void handleItems(Snake snake) {
        // un serpent malade ne peut rien ramasser
        if (snake.isSick()) {
            return;
        }

        FeaturesItem item = itemAt(snake.getHead());
        if (item == null) {
            return;
        }

        items.remove(item);

        switch (item.getItemType()) {
            case APPLE:
                snake.grow();
                snake.addPoint();
                spawnItem(ItemType.APPLE); // nouvelle règle : une pomme réapparaît
                spawnBonus();
                break;
            case SICK_BALL:
                snake.becomeSick(Snake.EFFECT_DURATION);
                break;
            case INVINCIBILITY_BALL:
                snake.becomeInvincible(Snake.EFFECT_DURATION);
                break;
            case BOX: // effet aléatoire : malade ou invincible
                if (random.nextBoolean()) {
                    snake.becomeSick(Snake.EFFECT_DURATION);
                } else {
                    snake.becomeInvincible(Snake.EFFECT_DURATION);
                }
                break;
        }
    }

    private boolean isFree(Position p) {
        if (walls[p.getX()][p.getY()] || itemAt(p) != null) {
            return false;
        }
        for (Snake snake : agents) {
            if (snake.occupé(p)) {
                return false;
            }
        }
        return true;
    }

    private void spawnItem(ItemType type) {
        ArrayList<Position> freeCells = new ArrayList<>();
        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                Position p = new Position(x, y);
                if (isFree(p)) {
                    freeCells.add(p);
                }
            }
        }

        if (freeCells.isEmpty()) {
            return;
        }

        Position p = freeCells.get(random.nextInt(freeCells.size()));
        items.add(new FeaturesItem(p.getX(), p.getY(), type));
    }

    private void spawnBonus() {
        if (random.nextDouble() >= pItem) {
            return;
        }
        ItemType[] bonus = {ItemType.SICK_BALL, ItemType.INVINCIBILITY_BALL, ItemType.BOX};
        spawnItem(bonus[random.nextInt(bonus.length)]);
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public boolean[][] getWalls() {
        return walls;
    }

    public ArrayList<Snake> getAgents() {
        return agents;
    }

    public ArrayList<Snake> getAllSnakes() {
        return allSnakes;
    }

    public ArrayList<FeaturesSnake> getSnakes() {
        ArrayList<FeaturesSnake> features = new ArrayList<>();
        for (Snake snake : agents) {
            features.add(snake.toFeatures());
        }
        return features;
    }

    public ArrayList<FeaturesItem> getItems() {
        ArrayList<FeaturesItem> copy = new ArrayList<>();
        for (FeaturesItem item : items) {
            copy.add(new FeaturesItem(item.getX(), item.getY(), item.getItemType()));
        }
        return copy;
    }
}
