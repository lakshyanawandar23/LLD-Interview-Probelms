public class Winner{
    public static boolean checkWinner(Board board,String symbol){
        int size=board.getSize();
        //check rows
        for(int i=0;i<size;i++){
            boolean win=true;
            for(int j=0;j<size;j++){
                if(board.board[i][j]==null || !board.board[i][j].equals(symbol)){
                    win=false;
                    break;
                }
            }
            if(win){
                return true;
            }
        }

        //check columns
        for(int j=0;j<size;j++){
            boolean win=true;
            for(int i=0;i<size;i++){
                if(board.board[i][j]==null || !board.board[i][j].equals(symbol)){
                    win=false;
                    break;
                }
            }
            if(win){
                return true;
            }
        }

        //check diagonals
        boolean win=true;
        for(int i=0;i<size;i++){
            if(board.board[i][i]==null || !board.board[i][i].equals(symbol)){
                win=false;
                break;
            }
        }
        if(win){
            return true;
        }

        win=true;
        for(int i=0;i<size;i++){
            if(board.board[i][size-1-i]==null || !board.board[i][size-1-i].equals(symbol)){
                win=false;
                break;
            }
        }
        return win;

    }
}