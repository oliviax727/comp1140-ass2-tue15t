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
     * Determines if a die string is well-formed as per the format
     * in README.md. Note that this method is placed here to be consistent with
     * the placement of the isDieValid function. Die strings, when the location
     * is included, only make sense in the context of a board.
     *
     * This function works by inspecting the ASCII values of each of the
     * characters given.
     *
     * @param die a string representing a die orientation and placement
     * @return true if the die string is well formed, otherwise false
     */
    public static boolean isDieWellFormed(String die) {
        return (die != null && die.length() == 3 &&
                ((die.charAt(0) >= 65 && die.charAt(0) <= 88) || // A-X
                        (die.charAt(0) >= 97 && die.charAt(0) <= 120)) && // a-x
                die.charAt(1) >= 97 && die.charAt(1) <= 103 && // a-g
                die.charAt(2) >= 49 && die.charAt(2) <= 55); // 1-7
    }

    /**
     * Applies the step (move) to the board.
     *
     * @param Step The step (move).
     */
    public void makeStep(Step Step) {}

    // For debugging
    public void printBoard() {}
}
