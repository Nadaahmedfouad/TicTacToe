import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;

public class GameFinishFrame extends JFrame {

    private TicTacToe mainFrame;
    private Image backgroundImage;

    public GameFinishFrame(TicTacToe mainFrame) {
        this.mainFrame = mainFrame;
        this.backgroundImage = new ImageIcon("C:\\Desktop\\OOPFProject\\Gameover.jpg").getImage();

        setTitle("Game Finished");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(350, 450); //asahn teb2a f nos



        BackgroundPanel mainPanel = new BackgroundPanel(backgroundImage);
        mainPanel.setLayout(new BorderLayout());



        JPanel buttonsPanel = new JPanel(new FlowLayout());
        buttonsPanel.setOpaque(false); // Make the panel transparent to show the background
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);

        ImageIcon backgroundImage = new ImageIcon("C:\\Desktop\\OOPFProject\\play-again4.png");



        JButton playAgainButton = new CustomButton(backgroundImage);
        playAgainButton.setPreferredSize(new Dimension(90, 20));
        // playAgainButton.setText("Play Again");
        playAgainButton.setFocusable(false);
        playAgainButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                disposeAllFrames();
                //StartPage s = new StartPage();
               try {
                    mainFrame.resetGame();
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                }

            }
        });
        buttonsPanel.add(playAgainButton);

        CustomButton exitButton=new CustomButton(new ImageIcon("C:\\Desktop\\OOPFProject\\QuitButton.png"));
        exitButton.setPreferredSize(new Dimension(70,20));
        exitButton.setFocusable(false);
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mainFrame.closeWriter();

                System.exit(0);

            }
        });
        buttonsPanel.add(exitButton);

        setContentPane(mainPanel);
        setVisible(true);
    }

    private void disposeAllFrames() {
        Window[] windows = Window.getWindows();
        for (Window window : windows) {
            if (window instanceof JFrame && window != this) {
                window.dispose();
            }
        }
    }
}



