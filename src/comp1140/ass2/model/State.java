package comp1140.ass2.model;

import java.security.InvalidParameterException;
import java.util.ArrayList;

import static comp1140.ass2.model.Player.BLACK;
import static comp1140.ass2.model.Player.WHITE;
import static comp1140.ass2.model.Turn.*;

// Represents a game state
public class State {

    private Board board; // Game board
    private Turn currentTurn; // Current turn
    private final Agent blackAgent; // Agent playing for black
    private final Agent whiteAgent; // Agent playing for white
    private final boolean isPur; // Is the game Cublino Pur or Contra?
    private boolean isFirstStep; // Is it the first step?

    /**
     * Constructor for a new game. This sets the starting player as white,
     * which has been confirmed in Piazza post @1051.
     *
     * @param blackAgent Black player agent
     * @param whiteAgent White player agent
     * @param isPur a boolean indicating if the game is of the Pur variant
     */
    State(Agent blackAgent, Agent whiteAgent, boolean isPur) {
        this.blackAgent = blackAgent;
        this.whiteAgent = whiteAgent;
        this.isPur = isPur;
        currentTurn = WHITE_TURN;
        this.board = Board.initialBoard();
    }

    /**
     * Creates a state based on a decoding string
     *
     * @param encoding The State encoding string
     * @param whiteIsCom Is the White player an AI?
     * @param blackIsCom Is the Black player an AI?
     */
    public State(String encoding, boolean whiteIsCom, boolean blackIsCom) {
        assert (isValid(encoding));
        this.blackAgent = blackIsCom? Agent.defaultAI(BLACK): Agent.defaultPlayer(BLACK);
        this.whiteAgent = whiteIsCom? Agent.defaultAI(WHITE): Agent.defaultPlayer(WHITE);
        this.isPur = isCharPur(encoding.charAt(0));
        currentTurn = Character.isUpperCase(encoding.charAt(0)) ? WHITE_TURN : Turn.BLACK_TURN;
        board = new Board(encoding.substring(1));
        if (isGameOver()) currentTurn = GAMEOVER;
    }

    /**
     * Creates a state based on a decoding string
     *
     * @param encoding The State encoding string
     */
    public State(String encoding) {
        this(encoding, true, false);
    }

    /**
     * @return Game board
     */
    public Board getBoard() {
        return board;
    }

    /**
     * @return The current turn
     */
    public Turn getCurrentTurn() {
        return currentTurn;
    }

    /**
     * @return The Agent playing for black
     */
    public Agent getBlackAgent() {
        return blackAgent;
    }

    /**
     * @return The Agent playing for white
     */
    public Agent getWhiteAgent() {
        return whiteAgent;
    }

    /**
     * @return The Agent playing for a given colour (black or white)
     */
    public Agent getAgent(Player colour) {
        return colour == Player.WHITE ? whiteAgent : blackAgent;
    }

    /**
     * Updates the game state after a move is played.
     *
     * @param step The step (move) that is played.
     */
    public void applyStep(Step step) {
        if (step.getType().isEnd()) {
            currentTurn = currentTurn.otherTurn();
            isFirstStep = true;
        } else {
            board.makeStep(step);
            isFirstStep = false;
        }
    }

    /**
     * @return An array of all legal steps (moves) available.
     */
    public Step[] getLegalSteps() {
        return null; //TODO Get Legal Steps
    }

    /**
     * Determines if a state string is well-formed as per the format
     * in README.md.
     *
     * @param stateString a string representing a game state
     * @return true if the input state is well formed, otherwise false
     */
    public static boolean isWellFormed(String stateString) {

        // Basic check
        if (stateString == null || stateString.length() == 0) return false;

        // Check first character
        if (!isValidGameType(stateString.charAt(0))) return false;

        // Check correct length
        if (stateString.length() % 3 != 1) return false;

        // Check each die is well-formed
        for (int i = 1; i < stateString.length(); i+=3)
            if (!isDieWellFormed(stateString.substring(i, i+3)))
                return false;

        return true;
    }

    /**
     * Determines if a game type character is valid. To be valid it must be
     * either 'P', 'C', 'p', or 'c'.
     *
     * @param c a character to be checked
     * @return true if the character is valid, otherwise false
     */
    private static boolean isValidGameType(char c) {
        return (c == 'P' || c == 'C' || c == 'p' || c == 'c');
    }

    /**
     * @param c a character to be checked
     * @return true if the character is for the Pur variant, false otherwise
     */
    private static boolean isCharPur(char c) {
        assert isValidGameType(c);
        return (c == 'P' || c == 'p');
    }

    /**
     * Determines if a die string is well-formed as per the format
     * in README.md. Note that this method is placed here because die strings,
     * when the location is included, only make sense in the context of
     * a game.
     *
     * This function works by inspecting the ASCII values of each of the
     * characters given.
     *
     * @param die a string representing a die orientation and placement
     * @return true if the die string is well formed, otherwise false
     */
    public static boolean isDieWellFormed(String die) {
        return die != null && die.length() == 3 &&
                Die.isValidCharacter(die.charAt(0)) &&
                Location.isLocationWellFormed(die.substring(1, 3));
    }

    /**
     * Determines whether the input state is valid. That is, it satisfies the
     * conditions below (copied from task specification):
     *
     * [Both Variants]
     * 1. The game state is well formed.
     * 2. No two dice occupy the same position on the board.
     *
     * [Pur]
     * 3. Each player has exactly seven dice.
     * 4. Both players do not have all seven of their dice on the opponent's end of the board (as the game would have
     * already finished before this)
     *
     * [Contra]
     * 5. Each player has no more than seven dice.
     * 6. No more than one player has a dice on the opponent's end of the board.
     *
     * @param stateString a string representing a game state
     * @return true if the input state is valid, otherwise false
     */
    public static boolean isValid(String stateString) {

        // Check condition 1.
        if (!isWellFormed(stateString)) return false;

        // Create a board with the dice on it.
        Board board = new Board(stateString.substring(1));

        // Count the number of dice (as well as those at the end of the board)
        // so that the conditions can be checked.

        int blackDice = board.getDiceFor(BLACK).size();
        int blackDiceAtEnd = board.getEndDiceFor(BLACK).size();
        int whiteDice = board.getDiceFor(WHITE).size();
        int whiteDiceAtEnd = board.getEndDiceFor(WHITE).size();

        // Condition #2 (check that no dice were overwritten)
        if (blackDice + whiteDice != stateString.length() / 3) return false;

        if (isCharPur(stateString.charAt(0))) {
            if (blackDice != 7 || whiteDice != 7) return false; // Condition #3
            if (blackDiceAtEnd == 7 && whiteDiceAtEnd == 7) return false; // Condition #4
        } else {
            if (blackDice > 7 || whiteDice > 7) return false; // Condition #5
            if (blackDiceAtEnd > 0 && whiteDiceAtEnd > 0) return false; // Condition #6
        }

        return true;
    }

    /**
     *
     * Determines if a step is valid and asserts that the step is well-formed.
     * For the Pur variant, a step is valid if all of the following are true:
     *  1. It represents either a tilt or a jump of a dice.
     *  2. The ending position of the step is not occupied.
     *  3. The step moves towards the opponent's end of the board or horizontally (along its current row).
     *  4. If it is a jump step, there is a dice in the position which is jumped over.
     *
     *  Note that this doesn't check whether the correct player is making the
     *  move.
     *
     *  It also doesn't check whether a die is in the location to be moved from
     *  (see @1008)
     *
     * @param str the string to check validity for
     * @return true if the step is valid, false otherwise
     */
    public boolean isStepValid(String str) {

        assert Step.isStepWellFormed(str);

        if (isPur) {

            Step step;

            // Condition #1
            try {
                step = new Step(str);
            } catch (InvalidParameterException e) {
                return false;
            }

            // Condition #1a (the end is on the board)
            if (!step.getEndLoc().onBoard()) return false;

            // Condition #2
            if (board.getPieceAt(step.getEndLoc()) != null) return false;

            // Condition #3 (plus checking that it isn't game over)
            if (currentTurn == GAMEOVER) return false;
            if ((step.getDir() == Direction.NORTH && currentTurn == BLACK_TURN)) return false;
            if ((step.getDir() == Direction.SOUTH && currentTurn == WHITE_TURN)) return false;

            // Condition #4
            if (step.getType() == Step.StepType.JUMP &&
                    board.getPieceAt(step.getMidLoc()) == null)
                return false;

            return true;
        } else
            throw new UnsupportedOperationException(
                    "The isGameOver does not yet support the Contra variant."
            );
    }

    /**
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {

        ArrayList<Die> whiteEndDice = board.getEndDiceFor(WHITE);
        ArrayList<Die> blackEndDice = board.getEndDiceFor(BLACK);

        if (isPur)
            return whiteEndDice.size() == 7 || blackEndDice.size() == 7;
        else
            throw new UnsupportedOperationException(
                    "The isGameOver does not yet support the Contra variant."
            );
    }

    /**
     * @return The result of the game if the game has finished.
     */
    public Result getResult() {
        assert isGameOver();

        if (isPur) {
            if (board.getScore(WHITE) > board.getScore(BLACK))
                return Result.WHITE_WIN;
            else if (board.getScore(BLACK) > board.getScore(WHITE))
                return Result.BLACK_WIN;
            else
                return Result.DRAW;
        } else
            throw new UnsupportedOperationException(
                    "The getResult does not yet support the Contra variant."
            );
    }

    /**
     * Returns a state as an encoding string.
     *
     * @return a string that encodes the game state
     */
    public String toEncoding() {
        char first = isPur?'P':'C';
        if (currentTurn == WHITE_TURN) first = (char)(first + 32);
        return first + board.toEncoding();
    }

    @Override
    public String toString() {
        return "Game state with current player: " + getCurrentTurn()
                + ", and scores: WHITE - " + board.getScore(WHITE) + "; BLACK - " + board.getScore(BLACK) + ";";
    }

}
