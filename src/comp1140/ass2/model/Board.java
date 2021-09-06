package comp1140.ass2.model;

public class Board {

    /**
     * Grid of pieces on board, with null for no die.
     * Note that the first index is the column (x-coordinate)
     * and the second is the row (y-coordinate).
     */
    private Die[][] pieces = new Die[7][7];

    // Board at the beginning of the game
    public static final Board initialBoard = null;

    /**
     * Create a board with the given dice placed on it. Note that this is NOT
     * a state string - it does not contain the initial character describing
     * the game type.
     *
     * @param dice the dice to add to the board.
     */
    Board(String dice) {
        assert dice.length() % 3 == 0;
        for (int i = 0; i < dice.length(); i += 3) {
            assert State.isDieWellFormed(dice.substring(i, i+3));
            Die die = new Die(dice.charAt(i));
            Location loc = new Location(dice.substring(i+1, i+3));
            setPieceAt(loc, die);
        }
    }

    /**
     * @param location Location on board
     * @return Piece at that location
     */
    public Die getPieceAt(Location location) {
        return pieces[location.x][location.y];
    }

    /**
     * Sets piece at the given board location to the die.
     * @param location Location on board
     * @param piece A die
     */
    private void setPieceAt(Location location, Die piece) {
        pieces[location.x][location.y] = piece;
    }

    /**
     * Applies the step (move) to the board.
     *
     * @param step The step (move).
     */
    public void makeStep(Step step) {
        assert (!step.getType().isEnd());
    }

    // For debugging
    public void printBoard() {}
}
