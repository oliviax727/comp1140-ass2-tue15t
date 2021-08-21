package comp1140.ass2.model;

public class Board {

    // Grid of pieces on board, with null for no die.
    private Die[][] pieces;

    // Board at the beginning of the game
    public static final Board initialBoard = null;

    // Construct a new instance of the initial board
    Board() {}

    /**
     * @param location Location on board
     * @return Piece at that location
     */
    public Die getPieceAt(Location location) { return null; }

    /**
     * Sets piece at the current board location to the die.
     *
     * @param location Location on board
     * @param piece A die
     */
    private void setPieceAt(Location location, Die piece) {}

    /**
     * Applies the step (move) to the board.
     *
     * @param Step The step (move).
     */
    public void makeStep(Step Step) {}

    // For debugging
    public void printBoard() {}
}
