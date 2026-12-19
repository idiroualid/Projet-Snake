package model;
public class SimpleGame extends Game {

    public SimpleGame(int maxTurn) {
        super(maxTurn) ; 
    }

    @Override 
    public void initializeGame() { 
        System.out.println(" initialisation du jeu SimpleGame");
    }

    @Override 
    public void takeTurn() { 
        System.out.println("Tour" + getCurrentTurn() + " du jeu en cours"); 
    }

    @Override 
    public boolean isGameOver() { 
        return false ; 
    }

    @Override 
    public void gameOver() { 
        System.out.println("Fin du jeu au tour " + getCurrentTurn());
    }

}