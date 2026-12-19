package model;

import strategy.RandomStrategy;
import strategy.Strategy;
import utils.FeaturesSnake;

public class SnakeFactory {

    public static Snake createSnake(FeaturesSnake features) {
        return createSnake(features, new RandomStrategy());
    }

    public static Snake createSnake(FeaturesSnake features, Strategy strategy) {
        return new Snake(features, strategy);
    }
}