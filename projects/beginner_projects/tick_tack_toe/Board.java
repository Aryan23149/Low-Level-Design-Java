import java.util.ArrayList;
import java.util.Scanner;
public class Board {
    private char [][] grid=new char[3][3];
    private Scanner input;
    public Boolean terminated;
    public Integer entries;

    public Board() {
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                grid[i][j]='\0';
            }
        }
        input=new Scanner(System.in);
        terminated=false;
        entries =0;
    }
    public void showGrid(){
        for (int i =0;i<3;i++){
            for (int j=0;j<3;j++){
                System.out.println(grid[i][j]);
            }
            System.out.println();
        }
    }
    public Boolean validateMove(ArrayList<Integer> Move){
        if(Move.get(0)>3|| 
        Move.get(1)>3 ||
        Move.get(0)<1 ||
        Move.get(1)<1 )
        {
            System.out.println("INVALID MOVE");
            return false;
        };
        boolean verify=grid[Move.get(0)-1][Move.get(1)]=='\0';
        if(!verify){
            System.out.println("Already Occupied Block");
        }
        return verify;
    }
    public void takeInput(Player C,ArrayList<Integer> Move){
        System.out.println("ENTER YOUR MOVE PLAYER "+C.getName());
        Integer m1,m2;
        System.out.println("ENTER ROW: ");
        m1=input.nextInt();
        input.nextLine();
        System.out.println("ENTER COLUMN: ");
        m2=input.nextInt();
        input.nextLine();

        Move.set(0,m1);
        Move.set(1,m2);

    }
    public void updateBoard(ArrayList<Integer> Move,Boolean turn){
        int row=Move.get(0)-1;
        int Column=Move.get(1)-1;
        if(turn){
            grid[row][Column]='X';
        }
        else{
            grid[row][Column]='O';
        }
        this.entries++;
    }
    private Integer checkFirstRow(){
        if(grid[0][0]=='X' || grid[0][1]=='X' || grid[0][2] =='X')
        {
            return 1;
        }
        if(grid[0][0]=='O' || grid[0][1]=='O' || grid[0][2] =='O')
            {
                return 2;
            }
        return 0;
    }
    private Integer checkSecondRow(){
        if(grid[1][0]=='X' || grid[1][1]=='X' || grid[1][2] =='X')
        {
            return 1;
        }
        if(grid[1][0]=='O' || grid[1][1]=='O' || grid[1][2] =='O')
            {
                return 2;
            }
        return 0;
    }
    private Integer checkThirdRow(){
        if(grid[2][0]=='X' || grid[2][1]=='X' || grid[2][2] =='X')
        {
            return 1;
        }
        if(grid[2][0]=='O' || grid[2][1]=='O' || grid[2][2] =='O')
            {
                return 2;
            }
        return 0;
    }
    private Integer checkFirstColumn(){
        if(grid[0][0]=='X' || grid[1][0]=='X' || grid[2][0] =='X')
        {
            return 1;
        }
        if(grid[0][0]=='O' || grid[1][0]=='O' || grid[2][0] =='O')
            {
                return 2;
            }
        return 0;
    }
    private Integer checkSecondColumn(){
        if(grid[0][1]=='X' || grid[1][1]=='X' || grid[2][1] =='X')
        {
            return 1;
        }
        if(grid[0][1]=='O' || grid[1][1]=='O' || grid[2][1] =='O')
            {
                return 2;
            }
        return 0;
    }
    private Integer checkThirdColumn(){
        if(grid[0][2]=='X' || grid[1][2]=='X' || grid[2][2] =='X')
        {
            return 1;
        }
        if(grid[0][0]=='O' || grid[1][0]=='O' || grid[2][0] =='O')
            {
                return 2;
            }
        return 0;
    }
    private Integer checkFirstDiagonal(){
        if(grid[0][0]=='X' || grid[1][1]=='X' || grid[2][2] =='X')
        {
            return 1;
        }
        if(grid[0][0]=='O' || grid[1][1]=='O' || grid[2][2] =='O')
            {
                return 1;
            }
        return 0;
    }
    private Integer checkSecondDiagonal(){
        if(grid[0][2]=='X' || grid[1][1]=='X' || grid[2][0] =='X')
        {
            return 1;
        }
        if(grid[0][2]=='O' || grid[1][1]=='O' || grid[2][0] =='O')
            {
                return 1;
            }
        return 0;
    }
    public Integer checkWinner(){
        // 0 for no winner 1 for A win and 2 For B win
        if(this.entries<=4){
            return 0;
        }
        if(this.entries==9){
            this.terminated=true;
        }
        int r1=checkFirstRow();
        int r2=checkSecondRow();
        int r3=checkThirdRow();
        int c1=checkFirstColumn();
        int c2=checkSecondColumn();
        int c3=checkThirdColumn();
        int d1=checkFirstDiagonal();
        int d2=checkSecondDiagonal();
        if(r1==1 || r2==1 || r3==1
                 || c1==1|| c2==1|| c3==1
                 || d1==1||d2==1
        ){
            this.terminated=true;
            return 1;
        }
        if(r1==2 || r2==2 || r3==2
            || c1==2|| c2==2|| c3==2
            || d1==2||d2==2
        ){
            this.terminated=true;
            return 2;
        }
        return 0;
    }
}
