package se.liu.mohal172.tetris;
import javax.swing.*;
import java.awt.*;

public class TetrisViewerOld
{
    private Board board;

    // Creates a game panel from the board.
    public TetrisViewerOld(Board board) {
	this.board = board;
    }

    // Displays the game board in a window.
    public void show(){
	JFrame frame = new JFrame("Tetris");
	JTextArea textArea = new JTextArea(board.getHeight(), board.getWidth());
	textArea.setText(BoardToTextConverter.convertToText(board));
	frame.setLayout(new BorderLayout());
	frame.add(textArea, BorderLayout.CENTER);
	textArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	frame.pack();
	frame.setVisible(true);
    }

    // Displays the game board.
    public void run() {
	show();
    }
}