
package se.liu.mohal172.tetris;
import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.util.Random;

/**
 * The Board class represents the game board in a Tetris game.
 */
public class Board
{
    private int blockSize;
    private List<BoardListener> listeners = new ArrayList<>();
    private SquareType[][] squares;
    private int width;
    private int height;
    private boolean gameOver = false;
    private Poly falling ;
    private Point fallingPos;
    private final static Random RND = new Random();
    private boolean nowFalling;
    private static final int MARGIN = 2;
    private static final int DOUBLE_MARGIN =  MARGIN*2;

    /**
     * Returns the position of the falling polyomino on the board.
     */
    public Point getFallingPos() {
	return fallingPos;
    }

    /**
     * Sets the falling polyomino and its position on the board.
     */
    public void setFalling(Poly poly, int x, int y) {

	    falling = poly;
	    fallingPos = new Point(x, y);
	    this.nowFalling = true;
	for (int h = 0; h < falling.getHeight() ; h++) {
	    for (int w = 0; w < falling.getWidth() ; w++) {
		if (falling.getSquares(h, w) != SquareType.EMPTY) {
		    squares[(fallingPos.y + w * blockSize)][(fallingPos.x + h * blockSize)] = falling.getSquares(h, w);
		}
	    }
	}
    }

    /**
     * Remove the squares occupied by the last falling Poly object from the game board at the specified position.
     */
    public void removeLastFalling(Poly poly, int x, int y) {
	for (int h = 0; h < falling.getHeight() ; h++) {
	    for (int w = 0; w < falling.getWidth() ; w++) {
		if (falling.getSquares(h, w) != SquareType.EMPTY) {
		    squares[(fallingPos.y + w * blockSize)][(fallingPos.x + h * blockSize)] = SquareType.EMPTY;
		}
	    }
	}
    }
    /**
     * Adds a listener to the board to be notified of any changes.
     */
    public void addBoardListener(BoardListener bl) {
	listeners.add(bl);
    }
    /**
     * Notifies all the registered listeners that the board has changed.
     */
    private void notifyListeners() {
	for (BoardListener bl : listeners) {
	    bl.boardChanged();
	}
    }
    public int getHeight() {
	return this.height;
    }
    public int getWidth() {
	return this.width;
    }
    public SquareType getSquares(int y, int x) {
	    return squares[y][x];
    }
    /**
     * Constructs a new Board with the specified width and height.
     */
    public Board(int width, int height) {
	this.width = width;
	this.height = height;
	this.squares = new SquareType[height+DOUBLE_MARGIN][width+DOUBLE_MARGIN];
	for (int col = 0; col < height + DOUBLE_MARGIN; col++) {
	    for (int row = 0; row < width + DOUBLE_MARGIN; row++) {
		if (col < MARGIN  || col >= height - MARGIN ||  row >= width ) {
		    squares[col][row] = SquareType.OUTSIDE;
		} else {
		    squares[col][row] = SquareType.EMPTY;
		}
	    }
	}
	// this kod for testing the boardtester.
	//setFalling(randPoly(),10,10);
	this.falling = null;
	this.fallingPos = null;
	this.blockSize =  Math.min(height / (height / 20), width / (width / 20) );
	notifyListeners();
    }
    public int getBlockSize() {
	return blockSize;
    }
    /**
     Generates a random polyomino and sets it as the falling polyomino on the board.
     */
    public Poly randPoly(){
	TetrominoMaker poly = new TetrominoMaker();
	int random = RND.nextInt(poly.getNumTypes());
	Poly newPoly = poly.getPoly(random);
	this.falling = newPoly;
	return falling;
    }

    /**
     * Returns the starting column for placing the specified polyomino on the board.
     * The polyomino is centered horizontally on the board.
    */
    public int getStartColumn(Poly poly) {
	int polyWidth = poly.getWidth() * blockSize;
	int boardWidth = this.getWidth();
	// Placera blocket centrerat horisontellt på spelplanen
	int startColumn = blockSize + (width / 2) - (polyWidth);

	return startColumn;
    }

    /**
     * Returns the square type at the specified coordinates on the board.
     * If there is a falling polyomino and the coordinates are within the boundaries of the falling piece,
     * it calculates the relative position of the coordinates in the falling piece and returns the square type.
     * Otherwise, it returns the square type at the given coordinates on the board.
     */
    public SquareType getVisibleSquareAt(int x, int y) {
	// om det finns en fallande tet och de givna kordinaterna är in bound av den fallande biten:
	if (falling != null && isFallingInside(x, y)) {
	    // beräkana den relativa postionen för den fallande biten i falling.
	    int relativeX = x - fallingPos.x;
	    int relativeY = y - fallingPos.y;
	    // om den realtiva pos är in bound och den är inte Square.empty :
	    if (relativeX >= 0 && relativeX < falling.getWidth() && relativeY >= 0 && relativeY < falling.getHeight()) {
		SquareType squareType = falling.getSquares(relativeX,relativeY);
		if (squareType != SquareType.EMPTY) {
		    return squareType;
		}
	    }
	}

	// annars retunera squaren för den angivna  koridnaten i board:
	return squares[x][y];
    }

    /**
     * Checks if the specified coordinates are within the boundaries of the falling polyomino.
     */
    private boolean isFallingInside(int x, int y) {
	// om ingen faller, den är inte i faling:
	if (fallingPos == null) {
	    return false;
	}
	// räkna gränsen för den fallande polyin
	int minX = fallingPos.x;
	int minY = fallingPos.y;
	int maxX = minX + falling.getWidth() - 1;
	int maxY = minY + falling.getHeight() - 1;
	// kolla om den angivna x och y kodinaterna är innanför gränserna för poly
	boolean inside = (x >= minX && x <= maxX && y >= minY && y <= maxY);

	return inside;
    }
    public Poly getFalling() {
	return falling;
    }
    /**
     * Advances the game by one tick.
     * It checks if the game is over and does nothing if it is.
     * If there is no falling polyomino, it clears completed rows, sets a new falling polyomino, and checks for collision.
     * If there is a collision in the falling direction, it stops the falling and places the falling polyomino on the board.
     * If there is a falling polyomino and no collision, it moves the falling polyomino down by one block.
     * The method then notifies the listeners of the board change.
     */
    public void tick() {
	if (gameOver) {
	    return; // do nothing if game over
	}
	//int blocksize = Math.min(getHeight()/20,getWidth()/10 );
	if (!nowFalling){
	    clear();
	    setFalling(randPoly(), getStartColumn(falling) , 0);
	    if(hasCollision(falling,fallingPos.x,fallingPos.y+blockSize)){
		setFalling(randPoly(), getStartColumn(falling) , 0);
		gameOver = true;
	    }
	}
	   else if(hasCollision(falling,fallingPos.x,fallingPos.y+blockSize)){
	       nowFalling = false;
	       for (int h = 0; h < falling.getHeight() ; h++) {
		   for (int w = 0; w < falling.getWidth() ; w++) {
		       if (falling.getSquares(h, w) != SquareType.EMPTY
			   ) {
				   squares[(fallingPos.y  + w * blockSize)][(fallingPos.x + h * blockSize)] = falling.getSquares(h, w);
			 }
		   }
	       }
	    }
	    else if (nowFalling) {
	    removeLastFalling(falling, fallingPos.x , fallingPos.y );
		setFalling(falling, fallingPos.x , fallingPos.y + blockSize);
	    }
	notifyListeners();
    }
    /**
     * Moves the falling polyomino in the specified direction.
     * If the direction is LEFT or RIGHT, the method checks for collisions before moving.
     * If the direction is DOWN, the method performs a rotation.
     * If the direction is UP, the method performs a rotation.
     * After the movement or rotation, the method notifies the listeners of the board change.
     */
    public void moveFalling(Direction newD) {
	//int blocksize = Math.min(getHeight()/20,getWidth()/10 );
	int oldX = fallingPos.x;
	int newX = oldX;
	switch (newD){
	    case LEFT:
		newX -= blockSize;
		if(nowFalling && !hasCollision(falling,newX,fallingPos.y)){
		    removeLastFalling(falling, oldX , fallingPos.y );
		    setFalling(falling, oldX - blockSize, fallingPos.y);
		}

		break;
	    case RIGHT:
		newX += blockSize;
		if (nowFalling && !hasCollision(falling,newX,fallingPos.y)) {
		    removeLastFalling(falling, oldX , fallingPos.y );
		    setFalling(falling, oldX + blockSize, fallingPos.y);
		}
		break;
	    case DOWN:
		rotate(Direction.DOWN);
		break;
	    case UP:
		rotate(Direction.UP);
		break;
	}
    }
    /**
     * Check if placing a given Poly object at the specified position on the game board would result in a collision.
     */
    public boolean hasCollision(Poly poly, int posX, int posY){
	removeLastFalling(falling, fallingPos.x , fallingPos.y );
	for (int i = 0; i < poly.getHeight(); i++) {
	    for (int j = 0; j < poly.getWidth(); j++) {
		if(poly.getSquares(j,i) != SquareType.EMPTY ){
		    int y = posY + blockSize * i;
		    int x = posX + blockSize * j;

			if(width  < x || x  < 0 || getSquares(y , x) != SquareType.EMPTY ){
			    return true;
			}
		    }

		}}
	setFalling(falling, fallingPos.x, fallingPos.y);
	return false;
    }
    /**
     * Rotates the falling polyomino in the specified direction.
     * If the direction is UP, it rotates the polyomino to the right.
     * If the direction is DOWN, it rotates the polyomino to the left.
     * The rotation is performed if it is possible without collisions.
     */
    public void rotate(Direction dir) {

	if (dir == Direction.UP) {
	    Poly rotatedFalling = falling.rotateRight();
	    if (nowFalling && !hasCollision(rotatedFalling, fallingPos.x, fallingPos.y) ){
		removeLastFalling(falling, fallingPos.x , fallingPos.y );
		falling = falling.rotateRight();
	    }
	}

	else if (dir == Direction.DOWN) {
	    Poly rotatedFalling = falling.rotateLeft();
	    if (nowFalling && !hasCollision(rotatedFalling, fallingPos.x, fallingPos.y) ){
		removeLastFalling(falling, fallingPos.x , fallingPos.y );
		falling = falling.rotateRight();
	    }
	}

    }

    /**
     * Clears completed rows on the board.
     * It checks each row and if it is completely filled with non-empty and non-outside squares,
     * it moves down all the rows above it and clears the completed row.
     * After clearing rows, the method notifies the listeners of the board change.
     */

    public void clear(){
	for (int i = 0; i < height / blockSize; i++) {
	    int row= i;
	    int notEmpty = 0;
	    for (int j = 0; j < width / blockSize; j++) {
		if (getSquares(row * blockSize, j * blockSize) != SquareType.EMPTY && getSquares(row * blockSize, j * blockSize) != SquareType.OUTSIDE ){
		    notEmpty++;
		}
	    }
		if(notEmpty == width / blockSize){
		    moveDown(i);
		    notEmpty =0;
		    System.out.println("Done");
		}
	}
	notifyListeners();
    }

    /**
     * Moves down all the rows above the specified row.
     */

    public void moveDown(int row){
	for (int i = row; i > 0 ; i--) {
	    for (int j = 0; j < width / blockSize; j++) {
		if(i * blockSize - blockSize == 0){
		    break;
		}
		    squares[i * blockSize][j * blockSize] = squares[i * blockSize - blockSize][j * blockSize];
		}
	    }
	notifyListeners();
	}

    /**
     * The main method to run the Tetris game.
     * It creates a new board, creates a TetrisViewer with the board, and shows the TetrisViewer.
     */

    public static void main(String[] args) {
	Board board1 = new Board(200, 400);
	TetrisViewer tetris = new TetrisViewer(board1);
	tetris.show();
    }
}