public class Player {
    private final String name;
    private final  String symbol;
    Player(String name,String Symbol){
        this.name=name;
        this.symbol=Symbol;
    }

    public String getSymbol(){
        return this.symbol;
    }
}