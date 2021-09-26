package comp1140.ass2.model;

import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static comp1140.ass2.model.Player.BLACK;
import static comp1140.ass2.model.Player.WHITE;
import static comp1140.ass2.model.Turn.*;

// Represents a game state
public class State {

    private Board board; // Game board
    private Turn currentTurn; // Current turn
    public final boolean isPur; // Is the game Cublino Pur or Contra?

    // Before the first step, this is null. Otherwise, it is the location of the dice being used.
    private Location locationOfDieInPlay = null;

    /**
     * Constructor for a new game. This sets the starting player as white,
     * which has been confirmed in Piazza post @1051.
     *
     * @param isPur a boolean indicating if the game is of the Pur variant
     */
    public State(boolean isPur) {
        this.isPur = isPur;
        currentTurn = WHITE_TURN;
        this.board = Board.initialBoard();
    }

    /**
     * Constructs a state based on a placement string.
     *
     * @param encoding The State placement string
     */
    public State(String encoding) {
        assert (isValid(encoding));

        this.isPur = isCharPur(encoding.charAt(0));
        board = new Board(encoding.substring(1));

        // Set the current turn. Note that it should be changed to GAMEOVER in
        //  in some cases, regardless of the capitalisation of the first
        //  character.
        currentTurn = Character.isUpperCase(encoding.charAt(0)) ? WHITE_TURN : Turn.BLACK_TURN;
        if (isGameOver()) currentTurn = GAMEOVER;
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
     * Updates the game state after a move is played.
     *
     * @param step The step (move) that is played.
     */
    public void applyStep(Step step) {
        if (step.getType().isEnd()) {
            currentTurn = currentTurn.otherTurn();
            locationOfDieInPlay = null;
        } else {
            board.makeStep(step);
            locationOfDieInPlay = step.getEndLoc();
        }
    }

    /**
     * getLegalSteps, useful for viewer and smart move generators
     *
     * @return An set of all legal steps available.
     */
    public Set<Step> getLegalSteps() {
        Set<Step> legalSteps = new HashSet<>();

        // No options if GameOver
        if (currentTurn == GAMEOVER) return legalSteps;

        if (isFirstStep())
            for (Location startLoc : Location.allLocations())
                legalSteps.addAll(getLegalStepsFromLoc(startLoc));
        else
            return getLegalStepsFromLoc(locationOfDieInPlay);

        return legalSteps;
    }

    private Set<Step> getLegalStepsFromLoc(Location startLoc) {
        Die startDie = board.getPieceAt(startLoc);
        Set<Step> legalSteps = new HashSet<>();

        // Check die exists at location
        if (startDie == null) return legalSteps;

        // Check that the owner matches the currentTurn
        if (!isTurn(startDie.owner)) return legalSteps;

        if (isFirstStep()) {
            // Tipping Steps
            for (Direction tipDir : Direction.stepDirections(startDie.owner)) {
                try {
                    Step tippingStep = new Step(startLoc, tipDir, Step.StepType.TIP);

                    // Check end location is unoccupied
                    if (board.getPieceAt(tippingStep.getEndLoc()) != null) continue;

                    legalSteps.add(tippingStep);
                } catch (InvalidParameterException ignored) {} // End location is off-board
            }
        } else {
            // End Move Step
            legalSteps.add(new Step());
        }

        // Jumping Steps (Pur only)
        if (isPur) {
            for (Direction jumpDir : Direction.stepDirections(startDie.owner)) {
                try {
                    Step jumpingStep = new Step(startLoc, jumpDir, Step.StepType.JUMP);

                    // Check end location is unoccupied
                    if (board.getPieceAt(jumpingStep.getEndLoc()) != null) continue;

                    // Check mid location is occupied
                    if (board.getPieceAt(jumpingStep.getMidLoc()) == null) continue;

                    legalSteps.add(jumpingStep);
                } catch (InvalidParameterException ignored) {
                    // End location is off-board
                }
            }
        }
        return legalSteps;
    }

    /**
     * @return Whether any steps have been made.
     */
    public boolean isFirstStep() {
        return locationOfDieInPlay == null;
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
     *  It also doesn't check whether a die is in the location to be moved from
     *  (see Piazza @1008). As a consequence, it also doesn't check whether the
     *  correct player is making the move (because there might not even be a
     *  die there).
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
                    "isStepValid does not yet support the Contra variant."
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
            return whiteEndDice.size() > 0 || blackEndDice.size() > 0;
    }

    /**
     * @return Is the current turn 'player's Turn.
     */
    public boolean isTurn(Player player) {
        if (player == BLACK && currentTurn == BLACK_TURN) return true;
        if (player == WHITE && currentTurn == WHITE_TURN) return true;
        return false;
    }

    /**
     * @return The result of the game if the game has finished.
     */
    public Result getResult() {
        assert isGameOver();

        if (isPur) {
            if (board.getScore(WHITE) > board.getScore(BLACK)) return Result.WHITE_WIN;
            else if (board.getScore(BLACK) > board.getScore(WHITE)) return Result.BLACK_WIN;
            else return Result.DRAW;
        } else
            throw new UnsupportedOperationException(
                    "The getResult does not yet support the Contra variant."
            );
    }

    /**
     * Returns a state as an placement string.
     *
     * @return a string that encodes the game state
     */
    public String toEncoding() {
        char first = isPur?'P':'C';
        if (currentTurn == BLACK_TURN) first = (char)(first + 32);
        return first + board.toEncoding();
    }

    /**
     * @return the state represented as a string
     */
    @Override
    public String toString() {
        return "Game state with current player: " + getCurrentTurn()
                + ", and scores: WHITE - " + board.getScore(WHITE) + "; BLACK - " + board.getScore(BLACK) + ";";
    }

}
