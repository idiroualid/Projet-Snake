package controlleur;
import model.SimpleGame;
import view.ViewCommand;
import view.ViewSimpleGame;

public class ControllerSimpleGame extends Abstractcontroller {
    
    private ViewCommand VC ; 
    private ViewSimpleGame VS ; 

    public ControllerSimpleGame( int maxturn) {
        super(new SimpleGame(maxturn)) ;

        getgame().init(); 
        VC = new ViewCommand(this) ; 
        VS = new ViewSimpleGame() ; 

        getgame().addObserver(VS);
        getgame().addObserver(VC);

    }

    

}
