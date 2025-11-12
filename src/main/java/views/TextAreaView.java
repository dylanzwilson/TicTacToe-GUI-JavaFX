package views;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import model.OurObserver;
import model.TicTacToeGame;

public class TextAreaView extends BorderPane implements OurObserver {
	GridPane pane = new GridPane();
	  
	TextField row = new TextField();
    TextField col = new TextField();
    Label rowLabel = new Label("Row");
    Label colLabel = new Label("Column");
    Button button = new Button("Make Move");
    TextArea message = new TextArea();

  private TicTacToeGame theGame;
 
  public TextAreaView(TicTacToeGame theModel) {
    theGame = theModel;
    initializePanel();
  }

  private void initializePanel() {
	  
    
    pane.add(row, 0, 0);
    pane.add(col, 0, 1);
    pane.add(rowLabel, 1, 0);
    pane.add(colLabel, 1, 1);
    pane.add(button, 0, 2);
   
    message.setStyle("-fx-border-color: blue; border-width: 10;");
    Font font = new Font("Arial", 22);
    message.setFont(font);
    message.setText("");
    this.setCenter(message);
    setTop(pane);
    
    button.setOnAction(new makeMove());
  }
  
  private class makeMove implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent event) {
			if (!isInteger(row.getText()) || !isInteger(col.getText()) ||
			Integer.parseInt(row.getText()) < 0 || Integer.parseInt(row.getText()) > 2 ||
			Integer.parseInt(col.getText()) < 0 || Integer.parseInt(col.getText()) > 2) {
				button.setText("Invalid move");
			} else {
				theGame.humanMove(Integer.parseInt(row.getText()), Integer.parseInt(col.getText()), false);
				message.setText(theGame.toString());
			}
		}
	}
 
  // This method is called by Observable's notifyObservers()
  @Override
  public void update(Object observable) {
    message.setText(theGame.toString());
    if (theGame.tied()) button.setText("Tied");
	else if (theGame.didWin('O')) button.setText("O wins");
	else if (theGame.didWin('X')) button.setText("X wins");
  }
  
  public boolean isInteger( String input ) {
	    try {
	        Integer.parseInt( input );
	        return true;
	    }
	    catch( Exception e ) {
	        return false;
	    }
	}
}