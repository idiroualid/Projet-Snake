import java.io.File;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import controlleur.ControllerSnakeGame;

public class TestSnake {

    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser(new File("layouts-20261009"));
        chooser.setDialogTitle("Choisir un layout");
        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        String layout = chooser.getSelectedFile().getPath();

        // l'index choisi correspond au nombre de joueurs humains
        String[] modes = {"IA seulement", "1 joueur", "2 joueurs"};
        int nbPlayers = JOptionPane.showOptionDialog(null,
                "Joueur 1 : flèches\nJoueur 2 : Z Q S D",
                "Mode de jeu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, modes, modes[1]);
        if (nbPlayers < 0) {
            return;
        }

        new ControllerSnakeGame(layout, 1000, nbPlayers);
    }
}
