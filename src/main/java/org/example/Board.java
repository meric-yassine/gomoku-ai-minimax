package org.example;

public class Board {
    private char[][] board;
    private int size;
    private static final char EMPTY = '.';

    public Board(int size) {
        this.size = size;
        board = new char[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = EMPTY;
            }
        }
    }

    public boolean perfomMove(int row, int col, char symbol) {
        if (row < 0 || row >= size || col < 0 || col >= size) return false;
        if (board[row][col] != EMPTY) return false;
        board[row][col] = symbol;
        return true;
    }

    public boolean isWinner(int row, int col, char symbol) {
        return countStreak(row, col, symbol, 1, 0) + countStreak(row, col, symbol, -1, 0) - 1 >= 5 ||
               countStreak(row, col, symbol, 0, 1) + countStreak(row, col, symbol, 0, -1) - 1 >= 5 ||
               countStreak(row, col, symbol, 1, 1) + countStreak(row, col, symbol, -1, -1) - 1 >= 5 ||
               countStreak(row, col, symbol, 1, -1) + countStreak(row, col, symbol, -1, 1) - 1 >= 5;
    }

    private int countStreak(int row, int col, char symbol, int dRow, int dCol) {
        int count = 0;
        while (row >= 0 && row < size && col >= 0 && col < size && board[row][col] == symbol) {
            count++;
            row += dRow;
            col += dCol;
        }
        return count;
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == EMPTY) return false;
            }
        }
        return true;
    }
    public void printBoard() {
        System.out.print("   ");
        for (int i = 0; i < size; i++) {
            System.out.printf("%2d ", i + 1);
        }
        System.out.println();

        for (int i = 0; i < size; i++) {
            System.out.printf("%2d ", i + 1);
            for (int j = 0; j < size; j++) {
                System.out.print(" " + board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public char[][] getBoard() {
        return board;
    }

    public int getSize() {
        return size;
    }
}
