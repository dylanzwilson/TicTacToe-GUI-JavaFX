// Author: Dylan Wilson

package views;

import java.util.Scanner;

import model.TicTacToeGame;

public class ConsoleGame {
	public static void main(String args[]) {
		TicTacToeGame game = new TicTacToeGame();
		game.startNewGame();
		
		Scanner sc = new Scanner(System.in);
		
		while (game.stillRunning()) {
			System.out.print("Enter row and column: ");
			String move[] = sc.nextLine().split(" ");
			game.humanMove(Integer.parseInt(move[0]), Integer.parseInt(move[1]), false);
			System.out.println(game.toString());
		}
		
		if (game.tied()) {
			System.out.println("Tie");
		} else if (game.didWin('O')) {
			System.out.println("O wins");
		} else {
			System.out.println("X wins");
		}
	}
}
