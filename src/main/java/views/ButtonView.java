package views;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import model.OurObserver;
import model.TicTacToeGame;

public class ButtonView extends BorderPane implements OurObserver {
	 GridPane mainPane;
	 GridPane buttonPane;
	
	 Label label;
	
	 Button topLeft;
	 Button topMiddle;
	 Button topRight;
	 Button middleLeft;
	 Button middleMiddle;
	 Button middleRight;
	 Button bottomLeft;
	 Button bottomMiddle;
	 Button bottomRight;
	
	private TicTacToeGame theGame;
	
	public ButtonView(TicTacToeGame theModel) {
	    theGame = theModel;
	    initializePanel();
	  }
	
	private void initializePanel() {
		mainPane = new GridPane();
		buttonPane = new GridPane();
		
		label = new Label("Click to make a move");
		
		topLeft = new Button("_");
		topMiddle = new Button("_");
		topRight = new Button("_");
		middleLeft = new Button("_");
		middleMiddle = new Button("_");
		middleRight = new Button("_");
		bottomLeft = new Button("_");
		bottomMiddle = new Button("_");
		bottomRight = new Button("_");
		
		buttonPane.add(topLeft, 0, 0);
		buttonPane.add(topMiddle, 1, 0);
		buttonPane.add(topRight, 2, 0);
		buttonPane.add(middleLeft, 0, 1);
		buttonPane.add(middleMiddle, 1, 1);
		buttonPane.add(middleRight, 2, 1);
		buttonPane.add(bottomLeft, 0, 2);
		buttonPane.add(bottomMiddle, 1, 2);
		buttonPane.add(bottomRight, 2, 2);
		
		mainPane.add(buttonPane, 0, 0);
		mainPane.add(label, 0, 1);
		
		this.setCenter(mainPane);
		
		topLeft.setOnAction(new press());
		topMiddle.setOnAction(new press());
		topRight.setOnAction(new press());
		middleLeft.setOnAction(new press());
		middleMiddle.setOnAction(new press());
		middleRight.setOnAction(new press());
		bottomLeft.setOnAction(new press());
		bottomRight.setOnAction(new press());
		bottomMiddle.setOnAction(new press());
	}
	
	private class press implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent event) {
			Button buttonClicked = (Button) event.getSource();
			if (buttonClicked == topLeft) theGame.humanMove(0, 0, false);
			else if (buttonClicked == topMiddle) theGame.humanMove(1, 0, false);
			else if (buttonClicked == topRight) theGame.humanMove(2, 0, false);
			else if (buttonClicked == middleLeft) theGame.humanMove(0, 1, false);
			else if (buttonClicked == middleMiddle) theGame.humanMove(1, 1, false);
			else if (buttonClicked == middleRight) theGame.humanMove(2, 1, false);
			else if (buttonClicked == bottomLeft) theGame.humanMove(0, 2, false);
			else if (buttonClicked == bottomMiddle) theGame.humanMove(1, 2, false);
			else if (buttonClicked == bottomRight) theGame.humanMove(2, 2, false);
			
			if (theGame.tied()) label.setText("Tie");
			else if (theGame.didWin('O')) label.setText("O wins");
			else if (theGame.didWin('X')) label.setText("X wins");
		}
	}
	
	
	
	
	
	@Override
	  public void update(Object observable) {
		char board[][] = theGame.getTicTacToeBoard();
		if (board[0][0] == 'O') topLeft.setText("O");
		if (board[1][0] == 'O') topMiddle.setText("O");
		if (board[2][0] == 'O') topRight.setText("O");
		if (board[0][1] == 'O') middleLeft.setText("O");
		if (board[1][1] == 'O') middleMiddle.setText("O");
		if (board[2][1] == 'O') middleRight.setText("O");
		if (board[0][2] == 'O') bottomLeft.setText("O");
		if (board[1][2] == 'O') bottomMiddle.setText("O");
		if (board[2][2] == 'O') bottomRight.setText("O");
		
		if (board[0][0] == 'X') topLeft.setText("X");
		if (board[1][0] == 'X') topMiddle.setText("X");
		if (board[2][0] == 'X') topRight.setText("X");
		if (board[0][1] == 'X') middleLeft.setText("X");
		if (board[1][1] == 'X') middleMiddle.setText("X");
		if (board[2][1] == 'X') middleRight.setText("X");
		if (board[0][2] == 'X') bottomLeft.setText("X");
		if (board[1][2] == 'X') bottomMiddle.setText("X");
		if (board[2][2] == 'X') bottomRight.setText("X");
		
		if (board[0][0] == '_') topLeft.setText("_");
		if (board[1][0] == '_') topMiddle.setText("_");
		if (board[2][0] == '_') topRight.setText("_");
		if (board[0][1] == '_') middleLeft.setText("_");
		if (board[1][1] == '_') middleMiddle.setText("_");
		if (board[2][1] == '_') middleRight.setText("_");
		if (board[0][2] == '_') bottomLeft.setText("_");
		if (board[1][2] == '_') bottomMiddle.setText("_");
		if (board[2][2] == '_') bottomRight.setText("_");
	  }

}
