
public class SimpleWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinner(Board board, Player player) {

        int size = board.getSize();
        Symbol symbol = player.getSymbol();
        for (int i = 0; i < size; i++) {
            boolean rowWin = true;

            for (int j = 0; j < size; j++) {
                if (board.getSymbol(i, j) != symbol) {
                    rowWin = false;
                    break;
                }
            }

            if (rowWin) {
                return true;
            }
        }

        for(int i = 0; i<size; i++){
            boolean colWin = true;
            for(int j = 0; j<size; j++){
                if(board.getSymbol(j,i) != symbol){
                    colWin = false;
                    break;
                }
            }
            if (colWin) {
                return true;
            }
        }

        boolean diagWin = true;
        for(int i=0; i<size; i++){
            if(symbol != board.getSymbol(i, i)){
                diagWin = false;
                break;
            }
        }
        if(diagWin){
            return true;
        }
        
        boolean antiDiagWin = true;
        for(int i =0; i<size; i++){
            if(symbol != board.getSymbol(i, size - 1 - i)){
                antiDiagWin = false;
                break;
            }
        }
        if(antiDiagWin){
            return true;
        }

        return false;
    }
}
