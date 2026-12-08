package com.poc;




import java.util.Scanner;

public class TicTocToe1 {

    // ANSI Colors
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String CYAN = "\u001B[36m";
    static final String BOLD = "\u001B[1m";
    static final String BLUE = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";

    static char[][] board = new char[3][3];

    static char player = 'X';

    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {

        // Initialize Board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = ' ';
            }
        }

        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║        TIC TAC TOE           ║");
        System.out.println("║          X  VS  O            ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.println(RESET);

        while (true) {

            printBoard();

            System.out.println(YELLOW + BOLD
                    + "\n" + player + "'s TURN!"
                    + RESET);

            System.out.print(CYAN + "Enter Row (0-2): " + RESET);
            int row = s.nextInt();

            System.out.print(CYAN + "Enter Column (0-2): " + RESET);
            int col = s.nextInt();

            System.out.println("Position: (" + row + "," + col + ")");

            // Validate Move
            if (row < 0 || row > 2 ||
                col < 0 || col > 2 ||
                board[row][col] != ' ') {

                System.out.println(RED + BOLD
                        + "Invalid Move! Please Try Again!"
                        + RESET);

                continue;
            }

            board[row][col] = player;

            // Check Winner
            if (checkWinner()) {

                System.out.println(GREEN + BOLD);
                System.out.println("********************************");
                System.out.println("    CONGRATULATIONS!");
                System.out.println("    PLAYER " + player + " WINS!");
                System.out.println("********************************");
                System.out.println(RESET);

                printBoard();

                break;
            }

            // Check Draw
            if (isBoardFull()) {

                System.out.println(PURPLE + BOLD);
                System.out.println("********************************");
                System.out.println("       MATCH DRAW!");
                System.out.println("       GREAT GAME!");
                System.out.println("********************************");
                System.out.println(RESET);

                printBoard();

                break;
            }

            // Switch Player
            player = (player == 'X') ? 'O' : 'X';
        }

        s.close();
    }

    // Check Board Full
    private static boolean isBoardFull() {

        for (int i = 0; i < board.length; i++) {

            for (int j = 0; j < board.length; j++) {

                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    // Check Winner
    private static boolean checkWinner() {

        // Check Rows
        for (int i = 0; i < board.length; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {

                return true;
            }
        }

        // Check Columns
        for (int i = 0; i < board.length; i++) {

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {

                return true;
            }
        }

        // Check Diagonal
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {

            return true;
        }

        // Check Reverse Diagonal
        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {

            return true;
        }

        return false;
    }

    // Print Beautiful 3x3 Board
    private static void printBoard() {

        System.out.println("\n" + BLUE + BOLD);
        System.out.println("              TIC TAC TOE");
        System.out.println(RESET);

        System.out.println("          0       1       2");
        System.out.println("      ┌───────┬───────┬───────┐");

        for (int i = 0; i < board.length; i++) {

            System.out.print("    " + i + " │");

            for (int j = 0; j < board[i].length; j++) {

                char value = board[i][j];

                if (value == 'X') {

                    System.out.print("  " + RED + BOLD
                            + "X" + RESET + "    ");

                } else if (value == 'O') {

                    System.out.print("  " + GREEN + BOLD
                            + "O" + RESET + "    ");

                } else {

                    System.out.print("       ");
                }

                System.out.print(BLUE + BOLD + "│" + RESET);
            }

            System.out.println();

            if (i < board.length - 1) {
                System.out.println(BLUE + BOLD
                        + "      ├───────┼───────┼───────┤"
                        + RESET);
            }
        }

        System.out.println(BLUE + BOLD
                + "      └───────┴───────┴───────┘"
                + RESET);
    }
}

