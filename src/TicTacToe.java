import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class TicTacToe {
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

        public static void main(String[] args) {

            Scanner in = new Scanner(System.in);
            boolean rePlay;

            do {
                clearBoard();
                String player = "X";
                boolean gameOver = false;

                while (!gameOver) {
                    display();
                    int row = SafeInput.getRangedInt(in, "Enter row (1-3)", 1, 3) - 1;
                    int col = SafeInput.getRangedInt(in, "Enter column (1-3)", 1, 3) - 1;

                    while (!isValidMove(row, col)) {
                        System.out.println("Invalid move! This spot is already taken :(");
                        row = SafeInput.getRangedInt(in, "Enter row (1-3)", 1, 3) - 1;
                        col = SafeInput.getRangedInt(in, "Enter column (1-3)", 1, 3) - 1;
                    }

                    board[row][col] = player;

                    if (isWin(player)) {
                        display();
                        System.out.println("Congradulations! Player " + player+ "Wins!");
                        gameOver = true;
                    }

                    else if (isTie()) {
                        display();
                        System.out.println("It's a tie!");
                        gameOver = true;
                    }

                    else {
                        player = player.equals("X") ? "O" : "X";
                    }
                }
                rePlay =  SafeInput.getYNConfirm(in, "Play Again?");
            }

            while (rePlay);
            System.out.println("Thank you for Playing!");
        }


    private static void clearBoard() {
        // Set all board cells to a space " "
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void display() {
        // Print the board in a readable Tic Tac Toe format
        System.out.println("\n  1   2   3");
        for (int r = 0; r < ROW; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < COL; c++) {
                System.out.print(board[r][c]);
                if (c < COL - 1) System.out.print(" | ");
            }
            System.out.println();
            if (r < ROW - 1) System.out.println(" ---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        // A move is valid if the cell is empty
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {

        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player) {

        for (int r = 0; r < ROW; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {

        for (int c = 0; c < COL; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {

        return (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
                ||
                (board[0][2].equals(player) &&
                        board[1][1].equals(player) &&
                        board[2][0].equals(player));
    }

    private static boolean isTie() {

        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COL; c++) {
                if (board[r][c].equals(" ")) {
                    return false; // still moves left
                }
            }
        }


        return !isWin("X") && !isWin("O");
    }
}

