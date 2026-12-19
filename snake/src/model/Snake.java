package model;

import java.util.ArrayList;

import strategy.Strategy;
import utils.AgentAction;
import utils.ColorSnake;
import utils.FeaturesSnake;
import utils.Position;

public class Snake {

    public static final int EFFECT_DURATION = 20;

    private ArrayList<Position> positions;
    private AgentAction lastAction;
    private ColorSnake colorSnake;
    private int invincibleTurns;
    private int sickTurns;
    private Strategy strategy;
    // dernière case de queue retirée, remise en place si le serpent mange une pomme
    private Position removedTail;
    private int score;
    private boolean alive = true;

    public Snake(FeaturesSnake features, Strategy strategy) {
        positions = new ArrayList<>();
        for (Position p : features.getPositions()) {
            positions.add(new Position(p.getX(), p.getY()));
        }
        lastAction = features.getLastAction();
        colorSnake = features.getColorSnake();
        invincibleTurns = features.isInvincible() ? EFFECT_DURATION : 0;
        sickTurns = features.isSick() ? EFFECT_DURATION : 0;
        this.strategy = strategy;
    }

    public Position getHead() {
        return positions.get(0);
    }

    public ArrayList<Position> getPositions() {
        return positions;
    }

    public int getSize() {
        return positions.size();
    }

    public AgentAction getLastAction() {
        return lastAction;
    }

    public void setLastAction(AgentAction lastAction) {
        this.lastAction = lastAction;
    }

    public ColorSnake getColorSnake() {
        return colorSnake;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public int getScore() {
        return score;
    }

    public void addPoint() {
        score++;
    }

    public boolean isAlive() {
        return alive;
    }

    public void kill() {
        alive = false;
    }

    public boolean isInvincible() {
        return invincibleTurns > 0;
    }

    public boolean isSick() {
        return sickTurns > 0;
    }

    public void becomeInvincible(int turns) {
        invincibleTurns = turns;
    }

    public void becomeSick(int turns) {
        sickTurns = turns;
    }

    public void Status() {
        if (invincibleTurns > 0) {
            invincibleTurns--;
        }
        if (sickTurns > 0) {
            sickTurns--;
        }
    }

    public boolean occupé(Position position) {
        for (Position p : positions) {
            if (p.getX() == position.getX() && p.getY() == position.getY()) {
                return true;
            }
        }
        return false;
    }

    public boolean hitsOwnBody() {
        Position head = getHead();
        for (int i = 1; i < positions.size(); i++) {
            if (positions.get(i).getX() == head.getX() && positions.get(i).getY() == head.getY()) {
                return true;
            }
        }
        return false;
    }

    public void move(Position newHead) {
        positions.add(0, newHead);
        removedTail = positions.remove(positions.size() - 1);
    }

    public void grow() {
        if (removedTail != null) {
            positions.add(removedTail);
            removedTail = null;
        }
    }

    public FeaturesSnake toFeatures() {
        ArrayList<Position> copy = new ArrayList<>();
        for (Position p : positions) {
            copy.add(new Position(p.getX(), p.getY()));
        }
        return new FeaturesSnake(copy, lastAction, colorSnake, isInvincible(), isSick());
    }
}