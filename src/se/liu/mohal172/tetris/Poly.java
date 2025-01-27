package se.liu.mohal172.tetris;

// Poly represents a polyomino in the Tetris game.
public class Poly {
    private SquareType[][] squares;
    private int width;
    private int height;

    // Constructs a polyomino with the specified squares.
    public Poly(SquareType[][] squares) {
        this.squares = squares;
        this.height = squares.length;
        this.width = squares[0].length;
    }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    // Gets the square type at the specified position.
    public SquareType getSquares(int x, int y) {

        if (x >= 0 && x < width && y >= 0 && y < height) {
            return squares[y][x];
        } else {
            return null;
        }
    }

    //  Rotates the polyomino 90 degrees to the right.
    public Poly rotateRight() {
        int size = squares.length;
        SquareType[][] newSquares = new SquareType[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                newSquares[col][size - 1 - row] = squares[row][col];
            }
        }
        return new Poly(newSquares);
    }

    //  Rotates the polyomino 90 degrees to the left.
    public Poly rotateLeft() {
        int size = squares.length;
        SquareType[][] newSquares = new SquareType[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                newSquares[size - 1 - col][row] = squares[row][col];
            }
        }
        return new Poly(newSquares);
    }
}