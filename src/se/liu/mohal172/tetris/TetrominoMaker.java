package se.liu.mohal172.tetris;
import java.util.Random;
public class TetrominoMaker {
    private final static Random RANDOM = new Random();

    // Returns the number of different tetromino types.
    public int getNumTypes() {
	return numTypes;
    }

    // Returns the tetromino at the given index.
    public Poly getPoly(int n) {
	if (n < 0 || n >= numTypes) {
	    throw new IllegalArgumentException("Invalid index: " + n);
	}
	return polyTypes[n];
    }

    // Returns a random tetromino.
    public Poly getRandomPoly() {
	int n = RANDOM.nextInt(numTypes);
	return getPoly(n);
    }

    // An array of tetromino types.
    private final Poly[] polyTypes = {
	    new Poly(new SquareType[][] { // I Poly(0)
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY },
		    { SquareType.I, SquareType.I, SquareType.I, SquareType.I },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY }
	    }),
	    new Poly(new SquareType[][] { // J Poly(1)
		    { SquareType.J, SquareType.EMPTY, SquareType.EMPTY },
		    { SquareType.J, SquareType.J, SquareType.J },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY }
	    }),
	    new Poly(new SquareType[][] { // L Poly(2)
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.L },
		    { SquareType.L, SquareType.L, SquareType.L },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY }
	    }),
	    new Poly(new SquareType[][] { // O Poly(3)
		    { SquareType.O, SquareType.O, },
		    { SquareType.O, SquareType.O, }
	    }),
	    new Poly(new SquareType[][] { // S Poly(4)
		    { SquareType.EMPTY, SquareType.S, SquareType.S },
		    { SquareType.S, SquareType.S, SquareType.EMPTY },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY }
	    }),
	    new Poly(new SquareType[][] { // T Poly(5)
		    { SquareType.EMPTY, SquareType.T, SquareType.EMPTY },
		    { SquareType.T, SquareType.T, SquareType.T },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY }
	    }),
	    new Poly(new SquareType[][] { // Z Poly(6)
		    { SquareType.Z, SquareType.Z, SquareType.EMPTY },
		    { SquareType.EMPTY, SquareType.Z, SquareType.Z },
		    { SquareType.EMPTY, SquareType.EMPTY, SquareType.EMPTY }
	    })
    };


    // The number of different tetromino types.
    private final int numTypes = polyTypes.length;


}