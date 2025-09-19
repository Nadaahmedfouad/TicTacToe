import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartPage extends JFrame implements ActionListener {
    private JTextField player1Field, player2Field;
    private JButton startButton;

    public StartPage() {
        // Set up the frame
        setTitle("Tic Tac Toe");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.YELLOW);
        setLayout(new GridLayout(3, 2));

        // Create and add components
        JLabel player1Label = new JLabel("Player 1:");
        player1Field = new JTextField();
        JLabel player2Label = new JLabel("Player 2:");
        player2Field = new JTextField();
        startButton = new JButton("Start Game");
        startButton.addActionListener(this);

        add(player1Label);
        add(player1Field);
        add(player2Label);
        add(player2Field);
        add(new JLabel()); // empty label for spacing
        add(startButton);

        // Make the frame visible
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startButton) {
            String player1 = player1Field.getText();
            String player2 = player2Field.getText();
          //  new GameBoard(player1, player2);
            dispose(); // close the start page
        }
    }

    public static void main(String[] args) {
        new StartPage();
    }
}
