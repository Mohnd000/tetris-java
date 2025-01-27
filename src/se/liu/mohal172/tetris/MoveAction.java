package se.liu.mohal172.tetris;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
  Represents an action to move the falling block in a specific direction.
  This action is associated with a key or button press event.
 */
public class MoveAction extends AbstractAction
{
    private  Board board;
    private Direction direction;

    // Constructs a MoveAction with the specified board and direction.
    public MoveAction(Board board, Direction direction) {
	this.board = board;
	this.direction = direction;
    }

    // Performs the move action when triggered by an event.
    @Override public void actionPerformed(final ActionEvent actionEvent) {
	    board.moveFalling(direction);
	}
}
