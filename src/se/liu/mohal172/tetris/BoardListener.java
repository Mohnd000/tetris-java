package se.liu.mohal172.tetris;

/**
 * Interface for listening to changes in the Tetris board.
 */
public interface BoardListener
{

    // Notifies the listener that the Tetris board has changed.
    public void boardChanged();
}
