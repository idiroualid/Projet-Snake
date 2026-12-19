import javax.swing.JFrame;

import controlleur.ControllerSimpleGame;
import model.SimpleGame;

public class test {

    public static void main(String[] args) {
        SimpleGame game = new SimpleGame(10);

        game.init();

        game.setTime(500);
        game.launch();

        ControllerSimpleGame CS = new ControllerSimpleGame(10);

    }

}