package comp1140.ass2.model;

// Represents a game state
public class State {

    private Board board; // Game board
    private Turn currentTurn; // Current turn
    private final Agent blackAgent; // Agent playing for black
    private final Agent whiteAgent; // Agent playing for white
    private final boolean isPur; // Is the game Cublino Pur or Contra?
    private boolean isFirstStep; // Is it the first step?
    private static Board initialBoard; // Board at start of the game

    /**
     * Constructor for a new game
     * @param blackAgent Black player agent
     * @param whiteAgent White player agent
     */
    State(Agent blackAgent, Agent whiteAgent, boolean isPur, boolean whiteTurn) {
        this.blackAgent = blackAgent;
        this.whiteAgent = whiteAgent;
        this.isPur = isPur;
        currentTurn = whiteTurn? Turn.WHITE_TURN: Turn.BLACK_TURN;
    }

    // Creates a state based on a decoding string
    public State(String encoding) {
        // Should probably call the method above
        // TODO State Decoding (Olivia)
        // To stop errors:
        this(null, null, false, false);
    }

    /**
     * @return Game board
     */
    public Board getBoard() {
        return null;
    }

    /**
     * @return The current turn
     */
    public Turn getCurrentTurn() {
        return null;
    }

    /**
     * @return The Agent playing for black
     */
    public Agent getBlackAgent() {
        return null;
    }

    /**
     * @return The Agent playing for white
     */
    public Agent getWhiteAgent() {
        return null;
    }

    /**
     * @return The Agent playing for a given colour (black or white)
     */
    public Agent getAgent(Player colour) {
        return null;
    }

    /**
     * Updates the game state after a move is played.
     *
     * @param step The step (move) that is played.
     */
    public void applyStep(Step step) {}

    /**
     * @return An array of all legal steps (moves) available.
     */
    public Step[] getLegalSteps() { return null; }

    public static boolean isWellFormed(String stateString) {
        // TODO (Zack)
        return false;
    }

    public static boolean isValid(String stateString) {
        // TODO (Zack)
        return false;
    }

    public static boolean isStepValid(Step step) {
        // TODO (Zack)
        return false;
    }

    /**
     * @return Whether the game is over.
     */
    public boolean isGameOver() {
        return false;
    }

    /**
     * @return The result of the game if the game has finished.
     */
    public Result getResult() {
        assert isGameOver();
        return null;
    }

    /**
     * @return Whether the game result is a draw.
     */
    public boolean isDraw() {
        assert isGameOver();
        return false;
    }

    /**
     * @return Returns the winner of the game.
     */
    public Player getWinner() {
        assert isGameOver();
        assert !isDraw();
        return null;
    }

    /**
     * @return The score calculated based off the current board.
     */
    public int getScore() {
        return 0;
    }

    // Returns a state as an encoding string
    public String toEncoding() {
        // TODO State Encoding (Olivia)
        return "";
    }

    @Override
    public String toString() {
        return "";
    }

}
