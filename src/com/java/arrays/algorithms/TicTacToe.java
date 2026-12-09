
package com.java.arrays.algorithms;

import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    static char player = 'X';

    static Scanner scanner = new Scanner(System.in);

    // ANSI Colors
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String BLUE = "\u001B[34m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String CYAN = "\u001B[36m";
    static final String PURPLE = "\u001B[35m";

    public static void main(String[] args) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                board[i][j] = ' ';
            }
        }

        System.out.println(CYAN + "================================" + RESET);
        System.out.println(GREEN + "       LET'S START TIC TAC TOE!" + RESET);
        System.out.println(CYAN + "================================" + RESET);

        while (true) {

            printBoard();

            System.out.println(YELLOW + "Player " + player + "'s Turn" + RESET);

            System.out.print(PURPLE + "Please choose the row (0-2): " + RESET);
            int row = scanner.nextInt();

            System.out.print(PURPLE + "Please choose the column (0-2): " + RESET);
            int col = scanner.nextInt();

            if (row < 0 || row > 2 || col < 0 || col > 2
                    || board[row][col] != ' ') {

                System.out.println(RED + "Invalid Move! Please try again." + RESET);
                continue;
            }

            board[row][col] = player;

            if (checkWinner()) {

                printBoard();

                System.out.println(GREEN + "================================" + RESET);
                System.out.println(GREEN + "      PLAYER " + player + " WINS!!" + RESET);
                System.out.println(GREEN + "================================" + RESET);

                break;
            }

            if (isBoardFull()) {

                printBoard();

                System.out.println(YELLOW + "================================" + RESET);
                System.out.println(YELLOW + "         GAME IS DRAWN!" + RESET);
                System.out.println(YELLOW + "================================" + RESET);

                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        scanner.close();
    }

    public static boolean isBoardFull() {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {

                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean checkWinner() {

        // Check rows
        for (int i = 0; i < board.length; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {

                return true;
            }
        }

        // Check columns
        for (int i = 0; i < board.length; i++) {

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {

                return true;
            }
        }

        // Check diagonal
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {

            return true;
        }

        // Check opposite diagonal
        if (board[2][0] == player &&
            board[1][1] == player &&
            board[0][2] == player) {

            return true;
        }

        return false;
    }

    public static void printBoard() {

        System.out.println(CYAN + "-------------" + RESET);

        for (int i = 0; i < board.length; i++) {

            System.out.print(CYAN + "| " + RESET);

            for (int j = 0; j < board[i].length; j++) {

                if (board[i][j] == 'X') {
                    System.out.print(RED + "X" + RESET);
                }
                else if (board[i][j] == 'O') {
                    System.out.print(BLUE + "O" + RESET);
                }
                else {
                    System.out.print(" ");
                }

                System.out.print(CYAN + " | " + RESET);
            }

            System.out.println();
            System.out.println(CYAN + "-------------" + RESET);
        }
    }
}
