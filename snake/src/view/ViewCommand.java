package view;
import javax.swing.*;

import controlleur.Abstractcontroller;
import model.Game;
import model.GameObserver;

import java.awt.*; 





public class ViewCommand implements GameObserver{
    private JFrame jFrame ; 
    private JButton restartButton ; 
    private JButton playButton ; 
    private JButton suivantButton ; 
    private JButton pauseButton ; 

    private JSlider speedSlider ; 
    private JLabel turnLabel ; 
    private Abstractcontroller controlleur ; 

    public ViewCommand( Abstractcontroller cont) {
        controlleur = cont ; 

        jFrame = new JFrame("Commande")  ; 
        jFrame.setSize(new Dimension(700,250)) ; 


        Dimension windowSize = jFrame.getSize() ; 
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment() ; 
        Point centerPoint = ge.getCenterPoint() ; 
        int dx = centerPoint.x - windowSize.width / 2;
        int dy = centerPoint.y - windowSize.height / 2 + 350;
        jFrame.setLocation(dx, dy);


        JPanel mainPanel = new JPanel(new GridLayout(2,1)) ; 

        JPanel buttonPanel = new JPanel(new GridLayout(1,4)) ; 

        restartButton = new JButton(new ImageIcon("src/icons-20261009/icon_restart.png"));
        playButton = new JButton(new ImageIcon("src/icons-20261009/icon_play.png"));
        suivantButton = new JButton(new ImageIcon("src/icons-20261009/icon_step.png"));
        pauseButton = new JButton(new ImageIcon("src/icons-20261009/icon_pause.png"));


        buttonPanel.add(restartButton);
        buttonPanel.add(playButton);
        buttonPanel.add(suivantButton);
        buttonPanel.add(pauseButton);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2));


        JPanel sliderPanel = new JPanel(new BorderLayout());
        JLabel sliderTitle = new JLabel("Number of turns per second", JLabel.CENTER);
        speedSlider = new JSlider(JSlider.HORIZONTAL, 1, 10, 5);
        speedSlider.setMajorTickSpacing(1);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        sliderPanel.add(sliderTitle, BorderLayout.NORTH);
        sliderPanel.add(speedSlider, BorderLayout.CENTER);
 
        turnLabel = new JLabel("Turn : 0", JLabel.CENTER);
        turnLabel.setFont(new Font("Arial", Font.BOLD, 14));
 
        bottomPanel.add(sliderPanel);
        bottomPanel.add(turnLabel);
 
        mainPanel.add(buttonPanel);
        mainPanel.add(bottomPanel);
 
        jFrame.getContentPane().add(mainPanel);
        jFrame.setVisible(true);




        restartButton.addActionListener(e -> {
        controlleur.restart();
        setInitialState();
         });

        playButton.addActionListener(e -> {
        controlleur.play();
        setRunningState();
        });

        suivantButton.addActionListener(e -> controlleur.step());
        
        pauseButton.addActionListener(e -> {
        controlleur.pause();
        setPausedState();
        });

        speedSlider.addChangeListener(e -> {
            if (!speedSlider.getValueIsAdjusting()) {
                controlleur.setSpeed(speedSlider.getValue());
            }
        });

        setInitialState();




    }

    
    public JButton getRestartButton() { return restartButton; };
    public JButton getPlayButton() { return playButton; };
    public JButton getStepButton() { return suivantButton; };
    public JButton getPauseButton() { return pauseButton; };
    public JSlider getSpeedSlider() { return speedSlider; };



    public void updateTurn(int turn) {
        turnLabel.setText("Turn : " + turn);
    }


      @Override
    public void update(Game game) {
        updateTurn(game.getCurrentTurn());
    }



    private void setInitialState() {
        restartButton.setEnabled(false);
        pauseButton.setEnabled(false);
        playButton.setEnabled(true);
        suivantButton.setEnabled(true);
    }
 
    private void setRunningState() {
        playButton.setEnabled(false);
        suivantButton.setEnabled(false);
        restartButton.setEnabled(true);
        pauseButton.setEnabled(true);
    }
 
    private void setPausedState() {
        playButton.setEnabled(true);
        suivantButton.setEnabled(true);
        restartButton.setEnabled(true);
        pauseButton.setEnabled(false);
    }



}
