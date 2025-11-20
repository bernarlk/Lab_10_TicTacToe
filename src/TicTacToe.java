import java.util.Scanner;

public class TicTacToe {


    // Class-level variables

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        boolean playAgain;

        /*

         MAIN GAME LOOP (play-again loop)

         DO
            • Clear the board
            • Set player to X
            • Reset move counter
            • Reset gameOver flag
            WHILE game not over
                • Display board
                • Get row & column from user (1–3)
                • Convert to array indices (0–2)
                • While move is invalid → reprompt
                • Place player's mark on board
                • Increment move counter
                • If moveCount >= 5 AND player wins → show win & end game
                • Else if tie → show tie & end game
                • Else toggle player (X ↔ O)
            END WHILE

            • Ask “Play again?”
         WHILE yes

         */
        do {
            clearBoard();
            String player = "X";
            int moveCount = 0;
            boolean gameOver = false;


            // Main Game Loop

            while (!gameOver) {
                display();

                // Get the move
                int row = SafeInput.getRangedInt(in, "Enter row (1-3)", 1, 3) - 1;
                int col = SafeInput.getRangedInt(in, "Enter column (1-3)", 1, 3) - 1;

                // Re-prompt if invalid move
                while (!isValidMove(row, col)) {
                    System.out.println("Invalid move! That spot is already taken.");
                    row = SafeInput.getRangedInt(in, "Enter row (1-3)", 1, 3) - 1;
                    col = SafeInput.getRangedInt(in, "Enter column (1-3)", 1, 3) - 1;
                }

                // Record the move
                board[row][col] = player;
                moveCount++;

                // Check win (possible after 5 moves)
                if (moveCount >= 5 && isWin(player)) {
                    display();
                    System.out.println("Player " + player + " WINS!");
                    gameOver = true;
                }
                // Check tie (possible after 7 moves)
                else if (moveCount >= 7 && isTie()) {
                    display();
                    System.out.println("It's a TIE!");
                    gameOver = true;
                }
                else {
                    // Toggle player (X ↔ O)
                    player = player.equals("X") ? "O" : "X";
                }
            }

            playAgain = SafeInput.getYNConfirm(in, "Play again?");

        } while (playAgain);

        System.out.println("Thanks for playing!");
    }


    // clearBoard

    /*
       Sets every cell on the 3×3 board to a blank space " "
       Outer loop → rows
       Inner loop → columns
     */
    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }


    // display

    /*
       Displays the Tic Tac Toe board to the console:

       Steps:
       1. Print column numbers
       2. Loop rows
          • print row number
          • loop columns: print each cell with | separators
       3. Print horizontal separators between rows
     */
    private static void display() {
        System.out.println("\n  1   2   3");
        for (int r = 0; r < ROWS; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c]);
                if (c < COLS - 1) System.out.print(" | ");
            }
            System.out.println();
            if (r < ROWS - 1) System.out.println(" ---+---+---");
        }
        System.out.println();
    }


    // isValidMove

    /*
       Returns true if the chosen cell is blank (" ")
       Returns false if it already contains X or O
     */
    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }


    // isWin

    /*
       A win occurs if:
       • Any row has 3 of the same player's symbol
       • Any column has 3 of the same player's symbol
       • Either diagonal has 3 of the same player's symbol

       Calls:
         isRowWin(player)
         isColWin(player)
         isDiagonalWin(player)
     */
    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }


    // isRowWin

    /*
       Check each row:
       If all 3 cells match the player's symbol → win
     */
    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }


    // isColWin

    /*
       Check each column:
       If all 3 cells match the player's symbol → win
     */
    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }


    // isDiagonalWin

    /*
       There are 2 diagonals:
       1. Top-left → bottom-right (0,0) (1,1) (2,2)
       2. Top-right → bottom-left (0,2) (1,1) (2,0)

       If either contains 3 of the same symbol → win
     */
    private static boolean isDiagonalWin(String player) {

        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) {
            return true;
        }

        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player)) {
            return true;
        }

        return false;
    }


    // isTie

    /*
       A tie occurs when:
       • The board is full AND
       • No player has won

       Method:
       Loop through ALL cells:
         • If ANY cell is blank → not a tie
       If no blank cells → tie
     */
    private static boolean isTie() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")) {
                    return false;
                }
            }
        }
        return true;
    }
}