package org.example;

import java.util.Scanner;

public class Game {
    private static final int SIZE = 9; // Board Size: 9x9

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board(SIZE);

        System.out.println("Welcome to Command-Line Gomoku Game!");
        System.out.println("Please select your game mode:\n1. Human vs Human\n2. Human vs AI");
        int mode = scanner.nextInt();
        scanner.nextLine();

        Player player1, player2;
        Minimax ai = null;

        if (mode == 1) {
            System.out.print("Player 1 Name: ");
            String name1 = scanner.nextLine();
            System.out.print("Player 1 Symbol (B/W): ");
            char sym1 = scanner.nextLine().toUpperCase().charAt(0);

            System.out.print("Player 2 Name: ");
            String name2 = scanner.nextLine();
            char sym2 = (sym1 == 'B') ? 'W' : 'B';

            player1 = new Player(name1, sym1);
            player2 = new Player(name2, sym2);
        } else {
            System.out.print("Your name: ");
            String name = scanner.nextLine();
            System.out.print("Choose your symbol (B/W): ");
            char humanSymbol = scanner.nextLine().toUpperCase().charAt(0);
            char aiSymbol = (humanSymbol == 'B') ? 'W' : 'B';

            if (humanSymbol == 'B') {
                player1 = new Player(name, humanSymbol);
                player2 = new Player("Computer", aiSymbol);
            } else {
                player1 = new Player("Computer", aiSymbol);
                player2 = new Player(name, humanSymbol);
            }
            ai = new Minimax(aiSymbol, humanSymbol);
        }

        Player currPlayer = player1;

        while (true) {
            board.printBoard();
            System.out.println(currPlayer.getName() + "'s turn (" + currPlayer.getSymbol() + ")");

            int row = 1, col = 1;

            if (mode == 2 && currPlayer.getName().equals("Computer")) {
                int[] move = ai.findGoodMove(board.getBoard(), currPlayer.getSymbol());
                row = move[0];
                col = move[1];
                System.out.println("Computer plays at: " + (row + 1) + ", " + (col + 1));
            } else {
                System.out.print("Enter row (1-" + SIZE + "): ");
                row = scanner.nextInt() - 1;
                System.out.print("Enter column (1-" + SIZE + "): ");
                col = scanner.nextInt() - 1;
                scanner.nextLine();
            }

            if (!board.perfomMove(row, col, currPlayer.getSymbol())) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            if (board.isWinner(row, col, currPlayer.getSymbol())) {
                board.printBoard();
                System.out.println(currPlayer.getName() + " wins!");
                break;
            }

            if (board.isFull()) {
                board.printBoard();
                System.out.println("It's a tie!");
                break;
            }

            currPlayer = (currPlayer == player1) ? player2 : player1;
        }
        scanner.close();
    }
}
