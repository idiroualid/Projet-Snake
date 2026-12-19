package model;
import java.util.ArrayList ; 
import java.util.List ; 



public abstract class Game implements Runnable {
    private int currentTurn ; 
    private int maxturn ; 
    private boolean isRunning ; 
    private Thread thread ; 
    private long time ; 
    private List<GameObserver> observers = new ArrayList<>() ; 

    public Game(int maxTurn) { 
        this.maxturn = maxTurn ; 

    }

    public void init() {
        currentTurn = 0 ; 
        isRunning = true ; 
        initializeGame() ; 
        notifyObservers() ; 
    }; 


    public void step() { 
        currentTurn ++ ; 
        boolean finished = isGameOver() || currentTurn >= maxturn ; 

        if (finished) { 
            isRunning = false ;
            gameOver() ; 
        } else {
            takeTurn() ; 
        }
        notifyObservers();
    }; 


    public void pause() {
        isRunning = false ; 
    }

    public void run() {
        while (isRunning) {
            step() ;

            try{
                Thread.sleep(time);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void launch() { 
        isRunning = true ; 
        thread = new Thread(this) ; 
        thread.start();
    }


     public void setTime(long time) {
        this.time = time;
    }
 
    


    public abstract void initializeGame() ; 
    public abstract void takeTurn() ; 
    public abstract boolean isGameOver() ; 
    public abstract void gameOver() ; 

    public int getCurrentTurn() {
        return currentTurn ; 
    }

    public void addObserver(GameObserver obs) {
        observers.add(obs) ; 
    }

    public void removeObserver(GameObserver obs) {
        observers.remove(obs);
    }

    protected void notifyObservers() {
        for (GameObserver obs : observers) {
            obs.update(this);
        }
    }



    
}

