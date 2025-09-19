import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

public class StartPage extends JFrame implements ActionListener {
    private static StartPage s;
    public JTextField player1Field, player2Field;
    private JButton startButton;

    //ba3rafhom bara elconstructor ashan ay had y2dar y access them outside the constructor
    private StartPage() {

        setTitle("Tic Tac Toe");// da title awel frame hytl3 ely hyb2a fe name
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// lama ados x ely fo2 khalas elgame t2fel

        // Create a background panel with an image
        // bahot image f image icon
        String imagePath = "C:\\Desktop\\OOPFProject\\TicTacToe.png";
        BackgroundPanel backgroundPanel = new BackgroundPanel(new ImageIcon(imagePath).getImage());
        backgroundPanel.setLayout(new GridBagLayout());


        JLabel player1Label = new JLabel("Player 1:");
        player1Label.setForeground(Color.WHITE); // color el player1
        player1Label.setFont(new Font("Verdana", Font.BOLD, 18));
        player1Field = new JTextField(10);

        JLabel player2Label = new JLabel("Player 2:");
        player2Label.setForeground(Color.WHITE);
        player2Label.setFont(new Font("verdana",Font.BOLD,18));
        player2Field = new JTextField(10);


        startButton = new JButton("Start");
        startButton.addActionListener(this);




        // hena ba3mek keda ashan azbat amaken elhaga ashal
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add some padding

        gbc.gridx = 0;
        gbc.gridy = 150;
        backgroundPanel.add(player1Label, gbc);

        gbc.gridx = 1;
        gbc.gridy = 150;
        backgroundPanel.add(player1Field, gbc);

        gbc.gridx = 0;
        gbc.gridy = 160;
        backgroundPanel.add(player2Label, gbc);

        gbc.gridx = 1;
        gbc.gridy = 160;
        backgroundPanel.add(player2Field, gbc);

        gbc.gridx = 0;
        gbc.gridy = 170;
        gbc.gridwidth = 2;
        backgroundPanel.add(startButton, gbc); // hena b add el button ala el panel
        startButton.setFocusable(false);

        // Add the background panel to the frame
        add(backgroundPanel);


        setVisible(true);
    }
    public static StartPage getInstance(){
        if(s==null)
            s=new StartPage();
        return s;
    }




    @Override

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startButton) {
            String player1 = player1Field.getText();
            String player2 = player2Field.getText();

            if (player1.isEmpty() || player2.isEmpty()) {
                // bt check law fe had madkhlsh name bta3o ytl3lo error message (ERROR_MESSAGE) de default mwgouda w btl3ly 3almt el error de mwgouda
                JOptionPane.showMessageDialog(this, "Please enter both player names to start the game.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    new TicTacToe(player1, player2);
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
                dispose(); // ha2fel ba el start page
            }
        }
    }


    }


