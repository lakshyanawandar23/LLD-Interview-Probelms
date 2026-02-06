public class Board {
    private int size;
    public String[][]  board;
    Board(int size){
        this.size=size;
        this.board=new String[size][size];
    }

    public boolean placeMove(int x,int y,String symbol){
        if(board[x][y]!=null){
            return false;
        }
        board[x][y]=symbol;
        return true;
    }

    public boolean isFull(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j]==null){
                    return false;
                }
            }
        }
        return true;
    }

     public int getSize(){
        return this.size;
     }

     public String[][] board(){
        return this.board;
     }

}