
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Player p1 = new Player("Alice", Symbol.X);
        Player p2 = new Player("Bob", Symbol.O);

        List<Player> players = List.of(p1, p2);

        WinningStrategy strategy =
            new SimpleWinningStrategy();

        TicTacToe game =
            new TicTacToe(3, players, strategy);

        while (game.getGameStatus() == GameStatus.IN_PROGRESS) {
            game.displayBoard();
            Player currentPlayer = game.getCurrentPlayer();
            System.out.println(currentPlayer.getName());
            int row = scanner.nextInt();
            int column = scanner.nextInt();
            try {
                game.makeMove(row, column);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }


        }
        game.displayBoard();

        if (game.getGameStatus() == GameStatus.WIN) {
            System.out.println(game.getWinner().getName() + " wins!");
        } else {
            System.out.println("Game is a draw!");
        }

        scanner.close();

            }
}
