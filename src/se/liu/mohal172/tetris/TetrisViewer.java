package se.liu.mohal172.tetris;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class TetrisViewer extends JPanel
{
    private Board board;

    // Creates a game panel from the board.
    public TetrisViewer(Board board) {
	this.board = board;
    }


    // ActionListener that invokes "tick" on the game board when an event occurs.
    // The event can be a timer event that updates the game board at regular intervals.

    private ActionListener newPos = new ActionListener() {
	@Override
	public void actionPerformed(ActionEvent event) {
	   board.tick();

	}
    };

    // Displays the game board in a window.
   // Creates the Tetris component, sets up the frame, and shows it on the window.
    public void show(){

	TetrisComponent tetrisComponent = new TetrisComponent(board);
	tetrisComponent.setPreferredSize(getPreferredSize());

	// Set up the main Tetris game window
	JFrame frame = new JFrame("Tetris");
	frame.setLayout(new MigLayout());
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.add(tetrisComponent, BorderLayout.CENTER);
	frame.pack();
	frame.setResizable(false);
	frame.setVisible(true);

	// Set up input mappings and actions
	InputMap inputMap = tetrisComponent.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	ActionMap actionMap = tetrisComponent.getActionMap();

	// Define input mappings for left, right, down, and up arrow keys
	inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moveLeft");
	actionMap.put("moveLeft",  new MoveAction(board, Direction.LEFT));

	inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moveRight");
	actionMap.put("moveRight", new MoveAction(board, Direction.RIGHT));

	inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "rotateleft");
	actionMap.put("rotateleft",new MoveAction(board, Direction.DOWN) );

	inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "rotateright");
	actionMap.put("rotateright",new MoveAction(board, Direction.UP) );

	Timer timer = new Timer(100,newPos);
	timer.start();
    }

    // Displays the game board.
    public void run() {
	show();
    }

}