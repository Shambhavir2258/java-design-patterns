import java.util.List;
import java.util.ArrayList;

public class TicTacToe{
    private Board board;
    private List<Player> players;
    private WinningStrategy winningStrategy;
    private GameStatus gameStatus;
    private int currentPlayerIndex;
    private List<Move> moveHistory;

    private Player winner;

    public TicTacToe(int size, List<Player> players, WinningStrategy winningStrategy){
        
        this.players = players;
        this.winningStrategy = winningStrategy;
        this.board = new Board(size);
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.currentPlayerIndex = 0;
        this.moveHistory = new ArrayList<>();
        this.winner = null;
    }
    public Player getCurrentPlayer(){
        return players.get(currentPlayerIndex);
    }
    public GameStatus getGameStatus(){
        return gameStatus;
    }
    private void switchTurn(){
        currentPlayerIndex =
        (currentPlayerIndex + 1) % players.size();

    }
    public void makeMove(int row, int column){
        if (gameStatus != GameStatus.IN_PROGRESS) {
                throw new IllegalStateException("Game is over");
            }

        Player player = getCurrentPlayer();
        board.placeSymbol(row, column, player.getSymbol());
        Move move = new Move(player, row, column);
        moveHistory.add(move);
        if(winningStrategy.checkWinner(board, player)){
            gameStatus = GameStatus.WIN;
            winner = player;
            return;
        }
        else if(board.isFull()){
            gameStatus = GameStatus.DRAW;
        }
        else{
            switchTurn();
        }

    }

    public Player getWinner() {
    return winner;
    }

    public void displayBoard() {
        board.displayBoard();
    }

    

}