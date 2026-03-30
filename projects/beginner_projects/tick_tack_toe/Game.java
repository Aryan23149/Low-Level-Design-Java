
import java.util.ArrayList;


public class Game {
    public int count;
    public Game(){
        this.count=0;
    }
    public boolean decideTurns(Player A,Player B){
        if(count%2==0){
            System.out.println("Player " + A.getName()+ " /' turns" );
            this.count++;
            return true;
        }
        else{
            System.out.println("Player " + B.getName()+ " /' turns" );
            this.count++;
        }
        return false;
    }
    public Player givePlayer(Player A,Player B){
        if(count%2==0) {
            return A;
        }
        return B;
    }
    public void updateHistoryOfMovesOfPlayer(Player C,ArrayList<Integer> Move){
        C.recordMoves(Move);
    }
    public void instructions(){
        System.out.println("Row number (1 2 or 3) then column number (1 2 or 3)");
        System.out.println("Like for choosing the centre box...enter 1 1");
    }
    public void decideWinner(Integer a,String Name1,String Name2){
        if(a==1){
            System.out.println("Player " +Name1+ "WINS");
        }
        else if(a==2){
            System.out.println("Player " +Name2+ "WINS");
        }
    }
}
