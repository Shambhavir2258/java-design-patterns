public class Board {
    private final int size;
    private final Symbol[][] grid;

    public Board(int size){
        if (size <= 0) {
            throw new IllegalArgumentException("Invalid board size");
        }
        this.size = size;
        this.grid = new Symbol[size][size];
    }
    public int getSize(){
        return size;
    }
    public Symbol getSymbol(int row, int column){
        return grid[row][column];

    }

    public boolean isValidMove(int row, int column){
        if(row>=0&&row<size&&column>=0&&column<size&&grid[row][column]==null){
            return true;
        }
        else{
            return false;
        }
    }

    public void placeSymbol(int row, int column, Symbol symbol){
        if(isValidMove(row, column)){
            grid[row][column] = symbol;
        }else{
            throw new IllegalArgumentException("Invalid move");
        }
    }
    public boolean isFull(){
        for(int i = 0; i<size; i++){
            for(int j = 0; j<size; j++){
                if(grid[i][j] == null){
                    return false;
                }
            }
        }
        return true;

    }
    public void displayBoard(){
        for(int i = 0; i<size; i++){
            for(int j = 0; j<size; j++){
                if(grid[i][j]!=null){
                    System.out.print(grid[i][j]);
                }else{
                    System.out.print("_");
                }
            }
            System.out.println();
        }
    }




}