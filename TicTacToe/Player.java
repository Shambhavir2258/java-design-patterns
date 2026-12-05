public class Player{
    private String name;
    private Symbol symbol;

    public Player(String name, Symbol symbol){
        this.symbol = symbol;
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public Symbol getSymbol(){
        return symbol;
    }
    

}