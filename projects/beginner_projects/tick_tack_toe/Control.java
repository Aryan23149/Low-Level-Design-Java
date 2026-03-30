import java.util.ArrayList;
import java.util.Scanner;
public class Control {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String  p1 =input.nextLine();
        String p2 =input.nextLine();

        Player A =new Player(p1,'X');
        Player B =new Player(p2, 'O');

        Board Matrix=new Board();

        Game g1=new Game();
        g1.instructions();


        while(!Matrix.terminated){
            Matrix.showGrid();
            
            Boolean turn = g1.decideTurns(A,B);
            Player  C=g1.givePlayer(A, B);
            Boolean validateMove= false;

            ArrayList<Integer> Move=new ArrayList<Integer>();
            Move.add(0);
            Move.add(1);
            while(validateMove!=true){
                Matrix.takeInput(C,Move);
                validateMove=Matrix.validateMove(Move);
            }

            Matrix.updateBoard(Move,turn);
            C.recordMoves(Move);
            Integer winner=Matrix.checkWinner();
            g1.decideWinner(winner,A.getName(),B.getName());
        }

    }
}
