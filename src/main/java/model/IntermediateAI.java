package model;

import java.util.Random;

public class IntermediateAI  implements TicTacToeStrategy {
	private static Random generator;
	
	public IntermediateAI() {
		generator = new Random();
	}

	@Override
	public OurPoint desiredMove(TicTacToeGame theGame) {
		boolean set = false;
		while (!set) {
			if (theGame.maxMovesRemaining() == 0)
		        throw new IGotNowhereToGoException(" -- Hey there programmer, the board is filled");
			
			
			
		}
		
		return null;
	}
}
