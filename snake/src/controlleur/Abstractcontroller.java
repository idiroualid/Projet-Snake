package controlleur;
import model.Game;

public abstract class Abstractcontroller {
    protected Game game ; 

    public Abstractcontroller(Game g) {
        game = g ; 
    }

    public void restart() {
        game.pause();
        game.init();
    }

    public void step() {
        game.step();
    } 

    public void play() {
        game.launch() ; 
    }

    public void pause() {
        game.pause() ; 
    }

    public void setSpeed( double speed) {
        long time = (long) (1000 / speed) ; 
        game.setTime(time);
    }

    public Game getgame() {
        return  game ; 
    }



}
