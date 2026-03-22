package org.example;

public class Minimax {
    private char aiSymbol;
    private char humanSymbol;
    private static final int MAX_DEPTH = 2;

    public Minimax(char aiSymbol, char humanSymbol) {
        this.aiSymbol = aiSymbol;
        this.humanSymbol = humanSymbol;
    }

    public int[] findGoodMove(char[][] board, char currentSymbol) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == '.') {
                    board[i][j] = aiSymbol;
                    int score = minimax(board, MAX_DEPTH, false, Integer.MIN_VALUE, Integer.MAX_VALUE);
                    board[i][j] = '.';

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }

        return bestMove;
    }

    private int minimax(char[][] board, int depth, boolean isMaximizing, int alpha, int beta) {
        int winner = evaluate(board);
        if (winner != 0 || depth == 0) {
            return winner;
        }

        if (isMaximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (board[i][j] == '.') {
                        board[i][j] = aiSymbol;
                        int eval = minimax(board, depth - 1, false, alpha, beta);
                        board[i][j] = '.';
                        maxEval = Math.max(maxEval, eval);
                        alpha = Math.max(alpha, eval);
                        if (beta <= alpha) return maxEval;
                    }
                }
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (board[i][j] == '.') {
                        board[i][j] = humanSymbol;
                        int eval = minimax(board, depth - 1, true, alpha, beta);
                        board[i][j] = '.';
                        minEval = Math.min(minEval, eval);
                        beta = Math.min(beta, eval);
                        if (beta <= alpha) return minEval;
                    }
                }
            }
            return minEval;
        }
    }


    private int evaluate(char[][] board) {
        if (hasWon(board, aiSymbol)) return 1000;
        if (hasWon(board, humanSymbol)) return -1000;
        return 0;
    }

    private boolean hasWon(char[][] board, char symbol) {
        int size = board.length;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (checkDirection(board, i, j, 1, 0, symbol) ||
                    checkDirection(board, i, j, 0, 1, symbol) ||
                    checkDirection(board, i, j, 1, 1, symbol) ||
                    checkDirection(board, i, j, 1, -1, symbol)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkDirection(char[][] board, int row, int col, int dRow, int dCol, char symbol) {
        int count = 0;
        for (int k = 0; k < 5; k++) {
            int r = row + k * dRow;
            int c = col + k * dCol;
            if (r < 0 || r >= board.length || c < 0 || c >= board.length) return false;
            if (board[r][c] != symbol) return false;
        }
        return true;
    }
}
