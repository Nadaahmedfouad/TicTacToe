import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Hello world!");
            //TicTacToe ticTacToe= new TicTacToe("nada","mayar");
            StartPage s1 = StartPage.getInstance(); //singleton desgin pattern
           // StartPage s2= new StartPage();
        }
        catch (Exception e){
            System.out.println("File not found");
        }
        finally {

        }
    }
}