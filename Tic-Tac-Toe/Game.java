public class Game{
    Board board;
    int size=3;
    List<Player>players;
   public Game(){
        this.board=new Board(size);
        this.players=new ArrayList<>();
    }

    public void addPlayer(String name,String symbol){
        if(players.size()>=2){
            System.out.println("Game is full");
            return;
        }
        players.add(new Player(name,symbol));
    }

    public void startGame(){
            int currentplayerindex=0;
            while (true) { 
              int x=new Scanner(System.in).nextInt();
              int y=new Scanner(System.in).nextInt();
              Player currentplayer=players.get(currentplayerindex);
              boolean moveplaced=board.placeMove(x,y,currentplayer.getSymbol());   
              if(!moveplaced){
                System.out.println("Invalid move");
                continue;
              }
              else {
                System.out.println(currentplayer.getSymbol()+" placed at "+x+","+y);
                if(winner.checkWinner(board,currentplayer.getSymbol())){
                    System.out.println(currentplayer.getSymbol()+" wins!");
                    break;
                }
                else if(board.isFull()){
                    System.out.println("It's a draw!");
                    break;
                }
              }
              currentplayerindex=(currentplayerindex+1)%players.size();
            }
    }

}