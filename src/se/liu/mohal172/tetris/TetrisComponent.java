package se.liu.mohal172.tetris;
import javax.swing.*;
import java.awt.*;

public class TetrisComponent extends JComponent implements BoardListener
{
    private Board board;

    // Constructs a TetrisComponent object with the specified board.
    public TetrisComponent(Board board) {
	this.board = board;
	this.board.addBoardListener(this);
    }
    //  Returns the preferred size of the TetrisComponent based on the dimensions of the board.
    @Override
    public Dimension getPreferredSize() {
	int width = board.getWidth();
	int height = board.getHeight();
	return new Dimension(width, height);
    }


    //  Draws the game board on the graphics context.
    private void drawBoard(Graphics g){
	final Graphics2D g2d = (Graphics2D) g;
	int blockSize = board.getBlockSize();

	Poly falling = board.getFalling();
	Point fallingPos = board.getFallingPos();

	for (int i = 0; i < board.getWidth(); i++) {
	    for (int j = 0; j < board.getHeight(); j++) {

		 SquareType square = board.getSquares(j, i);

		 if (square != SquareType.EMPTY  && square != SquareType.OUTSIDE){

		     paintBlock(g2d, square, i , j);
		 }
	    else{
		     paintBlock(g2d, square, i * blockSize, j*blockSize);
		}
	    }
    }}

    //  Paints a block with the specified square type on the graphics context.
    public void paintBlock(Graphics2D g2d, SquareType squareType, int column, int row) {
	g2d.setColor(getSquareColor(squareType));
	g2d.fillRect(column , row , board.getBlockSize() - 1, board.getBlockSize() - 1);
    }

    // Overrides the paintComponent method to draw the game board and falling block.
    @Override
    protected void paintComponent(Graphics g) {
	super.paintComponent(g);
	drawBoard(g);
	}

	// Returns the color associated with a specific SquareType.
	public Color getSquareColor(SquareType squareType) {
	    switch (squareType) {
		case EMPTY, OUTSIDE:
		    return Color.BLACK;
		case I:
		    return Color.YELLOW;
		case J:
		    return Color.BLUE;
		case L:
		    return Color.CYAN;
		case O:
		    return Color.ORANGE;
		case S:
		    return Color.GREEN;
		case T:
		    return Color.RED;
		case Z:
		    return Color.PINK;
		default:
		    return Color.GRAY;
	    }
	}

	//  Overrides the boardChanged method to repaint the component when the board changes.
    @Override public void boardChanged() {
	repaint();
    }
}