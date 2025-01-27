package se.liu.mohal172.tetris;

/**
  a class for converting a Tetris board to text representation.
 */
public class BoardToTextConverter{

    //  Converts the given Tetris board to a text representation.
    public static String convertToText(Board board){
	StringBuilder builder = new StringBuilder();
	for (int row = 0; row < board.getWidth(); row++) {
	    for (int col = 0; col < board.getHeight(); col++) {
		switch (board.getVisibleSquareAt(col,row)){
		    case EMPTY:
			builder.append(" ");
			break;
		    case I:
			builder.append("I");
			break;
		    case J:

			builder.append("J");
			break;
		    case L:
			builder.append("L");
			break;
		    case O:
			builder.append("O");
			break;
		    case S:
			builder.append("S");
			break;
		    case T:
			builder.append("T");
			break;
		    case Z:
			builder.append("Z");
			break;
		    case OUTSIDE:
			builder.append("-");
			break;
		}
	    }
	    builder.append("\n");
	}
	return  builder.toString();
    }
}
