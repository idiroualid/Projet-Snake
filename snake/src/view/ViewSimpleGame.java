package view;
import javax.swing.*;

import model.Game;
import model.GameObserver;

import java.awt.*; 


public class ViewSimpleGame implements GameObserver{ 
    private JLabel label ; 

    public ViewSimpleGame() { 

        JFrame jFrame = new JFrame();
        jFrame.setTitle("Game");
        jFrame.setSize(new Dimension(700, 700));
        Dimension windowSize = jFrame.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x - windowSize.width / 2 ;
        int dy = centerPoint.y - windowSize.height / 2 - 350;
        jFrame.setLocation(dx, dy);

        JPanel panel = new JPanel() ; 
        label = new JLabel("Turn : 0" , JLabel.CENTER) ; 
        label.setFont(new Font("Arial" , Font.BOLD , 20)) ; 
        panel.add(label) ; 


        jFrame.getContentPane().add(panel) ; 
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE) ; 
        jFrame.setVisible(true) ; 

    }

    public void updateTurn( int turn ) {
        label.setText("Turn : " + turn ) ; 
    }

    @Override 
    public void update (Game game) {
        updateTurn((game.getCurrentTurn()));
    }

    

}
