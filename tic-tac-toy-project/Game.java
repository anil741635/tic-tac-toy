
import java.util.Scanner;

class Game {

    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner sc;

    public Game() {
        board = new Board();
        sc = new Scanner(System.in);

        player1 = new Player("Player 1", 'X');
        player2 = new Player("Player 2", 'O');
        currentPlayer = player1;
    }

    public void start() {
        boolean gameOver = false;

        System.out.println("=== TIC TAC TOE GAME ===");

        while (!gameOver) {
            board.printBoard();
            System.out.println(currentPlayer.getName() +
                    " (" + currentPlayer.getMark() + "), enter row and column (0-2): ");

            int row = sc.nextInt();
            int col = sc.nextInt();

            if (board.placeMark(row, col, currentPlayer.getMark())) {

                if (board.checkWin(currentPlayer.getMark())) {
                    board.printBoard();
                    System.out.println( currentPlayer.getName() + " wins!");
                    gameOver = true;
                } else if (board.isFull()) {
                    board.printBoard();
                    System.out.println(" Game Draw!");
                    gameOver = true;
                } else {
                    switchPlayer();
                }
            } else {
                System.out.println(" Invalid move! Try again.");
            }
        }
        sc.close();
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }
}
