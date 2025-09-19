import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.Random;



public class TicTacToe implements ActionListener,WinChecks {

    String player1;
    int player1Score;
    int player2Score;
    File f = new File("C:\\Desktop\\OOPFProject\\Scores.txt");
   public PrintWriter p;

    {
        try {
            p = new PrintWriter(new FileWriter(f, true)); // ashan afdal el file open till program ends
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    String player2;
    Random random= new Random();// ashan yekhtr first player randomly
    JFrame frame= new JFrame(); //elframe ba da ely hahot gowa kol haga
    JPanel titleJpanel= new JPanel(); // da el panel ely hytl3 aleha dor meen

    JPanel btnJpanel= new JPanel(); // de el panel ely hyb2a fe el buttons btaat elgame
    JLabel textJlabel= new JLabel();
    CustomButton[] buttons= new CustomButton[9]; //ha3mel buttons f array ashan mafdlsh a add button button la h3mlha add b for loop

    boolean player1turn;



    ImageIcon backgroundforlabel= new ImageIcon("C:\\Desktop\\Button.jpeg"); //de ashabackground ely hytl3 aleha turn meen





    //gowa el constructor ha3mel kol haga better
    public TicTacToe(String x, String y) throws FileNotFoundException {
        player1=x;
        player2=y;
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //ashan lama ados ala (x) el game t2fel
        frame.setSize(1000,1000);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.gray);//kedakeda mesh bayna
        frame.setTitle("TicTacToe");
        frame.setVisible(true);

        textJlabel.setBackground(new Color(0,0,0)); //loun el bta3 ely httl3 aleha turn meen
       // Image scaled=backgroundforlabel.getImage().getScaledInstance(textJlabel.getWidth(), textJlabel.getHeight(), Image.SCALE_SMOOTH);
        //ImageIcon scaledBackgroundImage = new ImageIcon(scaled);

        //textJlabel.setIcon(scaledBackgroundImage);



        //textJlabel.setForeground(new Color(25,255,0));
        textJlabel.setForeground(Color.WHITE);
        textJlabel.setFont(new Font("Ink Free",Font.ITALIC,75));
        textJlabel.setHorizontalAlignment(JLabel.CENTER);// ashan tkoun f nos el label
        textJlabel.setText("text text");
        textJlabel.setOpaque(true);

        titleJpanel.setLayout(new BorderLayout()); //ashan ana ayza ahot el panel f makan mo3yn f el fframe
        titleJpanel.setBounds(0,0,800,100);
        titleJpanel.add(textJlabel);

        btnJpanel.setLayout(new GridLayout(3,3)); // da hahot rl buttons 3 f 3 ashan homa 9 buttons
        for (int i = 0; i < 9; i++) {
            ImageIcon backgroundImage = new ImageIcon("C:\\Desktop\\OOPFProject\\Inshallah.jpg");
            buttons[i] = new CustomButton(backgroundImage);
            btnJpanel.add(buttons[i]);
            buttons[i].setFont(new Font("Century Gothic", Font.BOLD, 150));
            buttons[i].setFocusable(false);
            buttons[i].addActionListener(this);
        }


        frame.add(titleJpanel,BorderLayout.NORTH); // de el heta ely hyb2a maktob fe turn meen
        frame.add(btnJpanel);

        firstturn(); // calls ely hybs2 elawel randomly





    }


    @Override
    //3amlt implement lel method outside el constructor
    public void actionPerformed(ActionEvent e) {

        for(int i=0;i<9;i++) {
            //b check en el event gayle men button
            if(e.getSource()==buttons[i]) {
                if(player1turn)//law x turn
                {
                    if(buttons[i].getText()=="") //bat2ked en button fady
                    {
                        buttons[i].setForeground(new Color(139,0,0));
                        //buttons[i].setForeground(new Color());
                        buttons[i].setText("X");
                        player1turn=false;
                        textJlabel.setText(player1+"'s turn");

                       CheckWinner();
                    }
                }
                else {
                    if(buttons[i].getText()=="") {
                        buttons[i].setForeground(new Color(0,0,0));
                        buttons[i].setText("O");
                        player1turn=true;
                        textJlabel.setText(player2+"'s turn");
                        CheckWinner();
                    }
                }
            }
        }
    }
    public void firstturn(){
        if(random.nextInt(2)==0)
        {
            player1turn =true;
            textJlabel.setText(player1+"'s turn");
        }
        else {

            player1turn =false;
            textJlabel.setText(player2+"'s turn");
        }




    }
    public void CheckWinner(){
        //check X win conditions
        if(
                (buttons[0].getText()=="X") &&
                        (buttons[1].getText()=="X") &&
                        (buttons[2].getText()=="X")
        ) {
            xWins(0,1,2);
        }
        if(
                (buttons[3].getText()=="X") &&
                        (buttons[4].getText()=="X") &&
                        (buttons[5].getText()=="X")
        ) {
            xWins(3,4,5);
        }
        if(
                (buttons[6].getText()=="X") &&
                        (buttons[7].getText()=="X") &&
                        (buttons[8].getText()=="X")
        ) {
            xWins(6,7,8);
        }
        if(
                (buttons[0].getText()=="X") &&
                        (buttons[3].getText()=="X") &&
                        (buttons[6].getText()=="X")
        ) {
            xWins(0,3,6);
        }
        if(
                (buttons[1].getText()=="X") &&
                        (buttons[4].getText()=="X") &&
                        (buttons[7].getText()=="X")
        ) {
            xWins(1,4,7);
        }
        if(
                (buttons[2].getText()=="X") &&
                        (buttons[5].getText()=="X") &&
                        (buttons[8].getText()=="X")
        ) {
            xWins(2,5,8);
        }
        if(
                (buttons[0].getText()=="X") &&
                        (buttons[4].getText()=="X") &&
                        (buttons[8].getText()=="X")
        ) {
            xWins(0,4,8);
        }
        if(
                (buttons[2].getText()=="X") &&
                        (buttons[4].getText()=="X") &&
                        (buttons[6].getText()=="X")
        ) {
            xWins(2,4,6);
        }
        //check O win conditions
        if(
                (buttons[0].getText()=="O") &&
                        (buttons[1].getText()=="O") &&
                        (buttons[2].getText()=="O")
        ) {
            oWins(0,1,2);
        }
        if(
                (buttons[3].getText()=="O") &&
                        (buttons[4].getText()=="O") &&
                        (buttons[5].getText()=="O")
        ) {
            oWins(3,4,5);
        }
        if(
                (buttons[6].getText()=="O") &&
                        (buttons[7].getText()=="O") &&
                        (buttons[8].getText()=="O")
        ) {
            oWins(6,7,8);
        }
        if(
                (buttons[0].getText()=="O") &&
                        (buttons[3].getText()=="O") &&
                        (buttons[6].getText()=="O")
        ) {
            oWins(0,3,6);
        }
        if(
                (buttons[1].getText()=="O") &&
                        (buttons[4].getText()=="O") &&
                        (buttons[7].getText()=="O")
        ) {
            oWins(1,4,7);
        }
        if(
                (buttons[2].getText()=="O") &&
                        (buttons[5].getText()=="O") &&
                        (buttons[8].getText()=="O")
        ) {
            oWins(2,5,8);
        }
        if(
                (buttons[0].getText()=="O") &&
                        (buttons[4].getText()=="O") &&
                        (buttons[8].getText()=="O")
        ) {
            oWins(0,4,8);
        }
        if(
                (buttons[2].getText()=="O") &&
                        (buttons[4].getText()=="O") &&
                        (buttons[6].getText()=="O")
        ) {
            oWins(2,4,6);
        }
        if (isBoardFull()) {
            noonewins();
        }
    }


    //ashan a23raf howa which buttons el x etsadst aleha ashan a23mel highlight leha lama x teksab
    public void xWins(int x,int y ,int z){
        buttons[x].setWinner(true);
        buttons[y].setWinner(true);
        buttons[z].setWinner(true);
        player1Score++;
        for(int i=0;i<9;i++){
            buttons[i].setEnabled(false);// ba2fel khalas eny madosh ala buttons

        }
        textJlabel.setText("Congratulations!!" +player1+" Wins");
        p.println("Winner Name:"+" " +player1);
        p.println("------------------------------------------------------------------------------------------");

        p.println();

        System.out.println(player1+"    "+player1Score);

         new GameFinishFrame(this);


    }

    public void oWins( int x, int y,int z){
        player2Score++;
        buttons[x].setWinner2(true);

        buttons[y].setWinner2(true);
        buttons[z].setWinner2(true);
        for(int i=0;i<9;i++){
            buttons[i].setEnabled(false);// ba2fel khalas eny madosh ala buttons

        }
        textJlabel.setText("Congratulations!!"    +player2+" Wins");
        p.println("Winner Name:"+" " +player2);
        p.println("------------------------------------------------------------------------------------------");

        p.println();

        System.out.println(player1+"    "+player1Score);


        new GameFinishFrame(this);


    }
    public boolean isBoardFull() {
        for (JButton button : buttons) {
            if (button.getText().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void noonewins(){
        textJlabel.setFont(new Font("Century Gothic", Font.BOLD, 150));
        textJlabel.setText("TIE!!");


        new GameFinishFrame(this);
    }
    public void closeWriter() {
        if (p != null) {
            p.close();
        }
    }
    public void resetGame() throws FileNotFoundException {
        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setEnabled(true);
            buttons[i].setWinner(false);
            buttons[i].setWinner2(false);
        }
       new TicTacToe(player1,player2);
    }
}





