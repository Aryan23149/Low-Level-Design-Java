import java.util.ArrayList;
public class Player{
    private String name;
    private char symbol;
    private ArrayList <ArrayList<Integer>>history;
    public Player(String name,char symbol){
        this.name=name;
        this.symbol=symbol;
        this.history=new ArrayList<ArrayList<Integer>>();
    }
    public String getName(){
        return this.name;
    }
    public char getSymbol(){
        return this.symbol;
    }
    public void recordMoves(ArrayList<Integer> move){
        history.add(move);
        return;
    }

}