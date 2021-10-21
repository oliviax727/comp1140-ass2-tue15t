package comp1140.ass2.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static comp1140.ass2.model.Player.*;
import static comp1140.ass2.model.Turn.*;
import static comp1140.ass2.model.WarOutcome.BattleOutcome;

/**
 * Represents a game state
 * @author everyone
 */
public class State {

    private final Board board; // Game board
    private Turn currentTurn; // Current turn
    private Turn endTurn; // If the game is over, the turn of the player who
                          //  would go next
    public final boolean isPur; // Is the game Cublino Pur or Contra?

    // Before the first step, this is null. Otherwise, it is the location of the dice being used.
    private Location locationOfDieInPlay = null;
    private final Set<Location> visitedLocations = new HashSet<>();

    // Determines if state has been prematurely ended by repetition
    private boolean drawByRepetition = false;

    // Keeps track of the states that have already been seen to determine draw
    //  by repetition.
    private Tally tally = new Tally();

    /**
     * Constructor for a new game. This sets the starting player as white,
     * which has been confirmed in Piazza post @1051.
     *
     * @param isPur a boolean indicating if the game is of the Pur variant
     * @author Olivia, modified by Zack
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
     * @author Olivia, modified by Zack
     */
    public State(String encoding) {
        assert (isValid(encoding));

        this.isPur = isCharPur(encoding.charAt(0));
        board = new Board(encoding.substring(1));

        // Set the current turn. Note that it should be changed to GAMEOVER in
        //  in some cases, regardless of the capitalisation of the first
        //  character.
        currentTurn = Character.isUpperCase(encoding.charAt(0)) ? WHITE_TURN : Turn.BLACK_TURN;
        if (isGameOver()) {
            endTurn = currentTurn;
            currentTurn = GAMEOVER;
        }
    }

    /**
     * @return Game board
     * @author Andrew
     */
    public Board getBoard() {
        return board;
    }

    /**
     * @return The current turn
     * @author Andrew
     */
    public Turn getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Updates the game state after a step is made.
     *
     * @param step The step that is made.
     * @author Olivia, modified by Andrew
     */
    public WarOutcome applyStep(Step step) {
        if (step.getType().isEnd()) {
            currentTurn = currentTurn.otherTurn();
            locationOfDieInPlay = null;
            visitedLocations.clear();
            drawByRepetition = tally.addState(this);
            if (isGameOver()) {
                endTurn = currentTurn;
                currentTurn = GAMEOVER;
            }
            return null;
        } else {
            visitedLocations.add(step.getStartLoc());
            board.makeStep(step);
            locationOfDieInPlay = step.getEndLoc();
        }
        if (!isPur && step.getType().isTip()) {

            // Create the WarOutcome and add the attacker to it
            WarOutcome outcome = new WarOutcome();
            BattleOutcome attackerBattle = new BattleOutcome(
                    step.getEndLoc(), scoreAgainst(step.getEndLoc()), false
            );
            outcome.battles.add(attackerBattle);

            // Loop through the adjacent locations and add them to the outcome
            for (Location adjLoc : step.getEndLoc().adjacentLocations()) {
                if (board.getPieceAt(adjLoc) == null) continue;
                if (board.getPieceAt(adjLoc).owner == Player.toPlayer(currentTurn)) continue;
                BattleOutcome battle = new BattleOutcome(adjLoc, scoreAgainst(adjLoc), false);
                outcome.battles.add(battle);
                // Detect when battles are lost
                if (attackerBattle.scoreAgainst > battle.scoreAgainst) attackerBattle.didLose = true;
                if (battle.scoreAgainst > attackerBattle.scoreAgainst) battle.didLose = true;
            }

            // Remove the dice at the locations where a battle was lost
            for (BattleOutcome battle : outcome.battles)
                if (battle.didLose) board.removeDieAt(battle.location);

            return outcome.battles.size() > 1 ? outcome : null;
        } else return null;
    }

    /**
     * Determines if a battle is won (i.e. the attacker wins)
     * @param attacker the location of the attacking die
     * @param defender the location of the defending die
     * @return true if the attacker wins, or false if the defender wins or the battle is a draw
     */
    @SuppressWarnings("unused")
    private boolean getBattleOutcome(Location attacker, Location defender) {
        if (!attacker.adjacentLocations().contains(defender))
            throw new IllegalArgumentException("Cannot calculate a battle when two dice aren't adjacent");
        if (board.getPieceAt(attacker).owner == board.getPieceAt(defender).owner)
            throw new IllegalArgumentException("Cannot initiate a battle between two dice of the same colour.");
        return scoreAgainst(defender) > scoreAgainst(attacker);
    }

    /**
     * Calculate the score against the die at a particular location. This
     * is part of the calculation of a battle.
     * @param location the location of the die to score against
     * @return the score against the die at the location given
     * @throws IllegalStateException if either the location isn't on the board
     * or there is no die there
     */
    private int scoreAgainst(Location location) {
        if (!location.onBoard())
            throw new IllegalArgumentException("The location is either off the board.");
        if (board.getPieceAt(location) == null)
            throw new IllegalArgumentException("There is no die at the given location.");

        Die die = board.getPieceAt(location);
        int score = 0;
        for (Location adjLoc : location.adjacentLocations())
            if (board.getPieceAt(adjLoc) != null && board.getPieceAt(adjLoc).owner != die.owner)
                score += board.getPieceAt(adjLoc).getValueAt(Direction.UP);
        return score;
    }

    /**
     * Updates the game state after a move is made.
     *
     * @param move The move that is made.
     * @author Andrew, modified by Zack
     */
    public WarOutcome applyMove(Move move) {
        if (move.isPass()) {
            currentTurn = currentTurn.otherTurn();
            locationOfDieInPlay = null;
            visitedLocations.clear();
            drawByRepetition = tally.addState(this);
            return null;
        } else {
            WarOutcome rtn = null;
            for (int i = 0; i < move.getMoveLength(); i++) {
                WarOutcome outcome = this.applyStep(move.getStep(i));
                if (outcome != null) rtn = outcome;
            }
            return rtn;
        }
    }

    /**
     * Get the legal moves from a particular state. Note that this will return
     * the ending few steps of a move if a move is already in progress in the
     * state.
     * @return a set of all possible legal moves
     */
    public Set<Move> getLegalMoves() {
        Set<Move> moves = getLegalMovesReversed();
        if (currentTurn == GAMEOVER) return moves;
        for (Move move : moves) move.reverseSteps();
        return moves;
    }

    /**
     * Get the legal moves from a particular state but with each move reversed.
     * This is done because it is faster to recurse on.
     * @return a set of all possible legal moves, reversed
     */
    private Set<Move> getLegalMovesReversed() {

        HashSet<Move> moves = new HashSet<>();

        Set<Step> steps = getLegalSteps();

        if (steps.size() == 0) {
            moves.add(Move.PASS);
            return moves;
        }

        for (Step step : steps) {
            if (step.getType().isEnd()) {
                Move move = new Move();
                move.addStep(new Step());
                moves.add(move);
            } else {
                State newState = this.deepCopy();
                newState.applyStep(step);
                Set<Move> suffixes = newState.getLegalMovesReversed();
                for (Move suffix : suffixes) {
                    suffix.addStep(step);
                    moves.add(suffix);
                }
            }
        }
        return moves;
    }

    /**
     * Generates all legal steps that can be made from the current state.
     * This method can be used by the Game UI, and a 'smart' move-making AI, and to generally generate moves.
     *
     * If the state is GameOver, then getLegalSteps() will return an empty set.
     * getLegalSteps, useful for viewer and smart move generators
     *
     * Also note that this will not allow steps that retrace their steps.
     * While these steps may technically be allowed, they are confusing for
     * both the UI and the AI, and can be achieved through less steps so there
     * is no material difference allowing them.
     *
     * @return A set of all legal steps available from 'this' state.
     * @author Andrew
     */
    public Set<Step> getLegalSteps() {
        Set<Step> legalSteps = new HashSet<>();

        if (currentTurn == GAMEOVER) return legalSteps;

        if (isFirstStep())
            for (Location startLoc : Location.allLocations()) // Can move 'any' die.
                addLegalStepsFromLoc(legalSteps, startLoc);
        else
            addLegalStepsFromLoc(legalSteps, locationOfDieInPlay); // Must keep moving the same die.

        return legalSteps;
    }

    /**
     * A public wrapper around the method below. It also has a return type
     * rather than modifying a parameter and also checks that the right die
     * is in play.
     * @param startLoc the location for steps to originate from
     * @author Zack
     */
    public Set<Step> getLegalStepsFromLoc(Location startLoc) {
        Set<Step> steps = new HashSet<>();
        if (locationOfDieInPlay == null || locationOfDieInPlay.equals(startLoc))
            addLegalStepsFromLoc(steps, startLoc);
        return steps;
    }

    /**
     * @return whether an ending step is a valid move for this state
     * @author Zack
     */
    public boolean canEnd() {
        Set<Step> steps = getLegalSteps();
        for (Step step : steps)
            if (step.getType().isEnd()) return true;
        return false;
    }

    /**
     * Helper method of getLegalSteps() that generates all the legal steps starting
     * at a given location, and then adds them to the legalSteps set.
     *
     * For a step to originate at a given location I check,
     *  1. A die exists at the specified location
     *  2. The current turn must match the owner of the die at that location.
     *
     * @param legalSteps Set of legal steps in which the new steps are added.
     * @param startLoc Starting location of the steps to be generated.
     * @author Andrew
     */
    private void addLegalStepsFromLoc(Set<Step> legalSteps, Location startLoc) {
        Die startDie = board.getPieceAt(startLoc);

        if (!isFirstStep()) // Moved up for Contra battles.
            legalSteps.add(new Step()); // End Move Step

        // Condition #1: Check die exists at location
        if (startDie == null) return;

        // Condition #2: Check that the owner matches the currentTurn
        if (!isTurn(startDie.owner)) return;

        if (isFirstStep())
            addLegalStepsOfType(legalSteps, Step.StepType.TIP, startLoc); // Tipping Steps

        // Jumping Steps (Pur only)
        if (isPur) addLegalStepsOfType(legalSteps, Step.StepType.JUMP, startLoc);
    }

    /**
     * Helper method of addLegalStepsFromLoc() that generates all the legal steps,
     * of a given type (either TIP or JUMP), starting at a given location, and then
     * adds them to the legalSteps set.
     *
     * For a tipping or jumping step to be legal, in this method we check
     *  1. The end location is on the board.
     *  2. The end location must be unoccupied
     *      a. (later added by Zack) and not previously visited
     *  3. For a jump step, the 'middle' location must be occupied.
     *
     * @param legalSteps Set of legal steps in which the new steps are added.
     * @param stepType Type of step to be generated. Either a TIP or a JUMP.
     * @param startLoc Starting location of the steps to be generated.
     * @author Andrew
     */
    private void addLegalStepsOfType(Set<Step> legalSteps, Step.StepType stepType, Location startLoc) {
        assert !stepType.isEnd();

        for (Direction stepDir : Direction.stepDirections(board.getPieceAt(startLoc).owner)) {
            try {
                Step step = new Step(startLoc, stepDir, stepType);

                // Condition #2: Check end location is unoccupied
                if (board.getPieceAt(step.getEndLoc()) != null) continue;

                // Condition #2a: Check end location hasn't been visited
                if (visitedLocations.contains(step.getEndLoc())) continue;

                // Condition #3: Check middle location is occupied for Jump
                if (stepType.isJump() && board.getPieceAt(step.getMidLoc()) == null) continue;

                legalSteps.add(step);
            } catch (IllegalArgumentException ignored) {
                // Condition #1: End location is off-board
            }
        }
    }

    /**
     * @return the first legal step
     * @author Andrew
     */
    public Step firstLegalStep() {
        return getLegalSteps().iterator().next();
    }

    /**
     * @return Whether any steps have been made.
     * @author Andrew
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
     * @author Zack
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
     * @author Zack
     */
    private static boolean isValidGameType(char c) {
        return (c == 'P' || c == 'C' || c == 'p' || c == 'c');
    }

    /**
     * @param c a character to be checked
     * @return true if the character is for the Pur variant, false otherwise
     * @author Zack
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
     * @author Zack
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
     * @author Zack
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
     * Check if a move is valid, meaning it must satisfy:
     *  1. The starting position of the move contains a dice belonging to the player who's turn it is.
     *  2. All steps in the move are valid.
     *  3. The move contains at least one step.
     *  4. Only the first step may be a tipping step.
     *  5. The starting and ending positions of the moved dice are different.
     * @param str the string to check validity of
     * @return true if the move is valid, false otherwise
     * @author Zack
     */
    public boolean isMoveValid(String str) {

        if (isPur) {

            // Covers condition #3
            if (!Move.isWellFormed(str)) return false;

            Move move = new Move(str);

            // Condition #1
            Die piece = board.getPieceAt(move.getStep(0).getStartLoc());
            if (piece == null || piece.owner != toPlayer(currentTurn)) return false;

            // Condition #2
            for (int i = 0; i < move.getMoveLength() - 1; i++)
                if (!isStepValid(move.getStep(i).toEncoding())) return false;

            // Condition #4
            for (int i = 1; i < move.getMoveLength() - 1; i++)
                if (move.getStep(i).getType().isTip()) return false;

            // Condition #5
            //noinspection RedundantIfStatement
            if (move.startLoc() == move.endLoc()) return false;

            return true;
        } else
            throw new UnsupportedOperationException(
                    "isMoveValid does not support the Contra variant."
            );
    }

    /** Determines if a step is valid and asserts that the step is well-formed.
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
     * @author Zack
     */
    public boolean isStepValid(String str) {

        assert Step.isStepWellFormed(str);

        if (isPur) {

            Step step;

            // Condition #1
            try {
                step = new Step(str);
            } catch (IllegalArgumentException e) {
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
                    "isStepValid does not support the Contra variant."
            );
    }

    /**
     * This was changed to private because this information is stored in the
     * currentTurn field which should be accessed by getCurrentTurn.
     * This function is only to be used internally.
     * DON'T MAKE THIS PUBLIC!
     * @return true if the game is over, false otherwise
     * @author Zack, modified by Andrew
     */
    private boolean isGameOver() {

        if (currentTurn == null || currentTurn == GAMEOVER)
            throw new IllegalStateException("Cannot determine if a game is over" +
                            "when currentTurn is null or GAMEOVER");

        if (drawByRepetition) return true;

        ArrayList<Die> whiteEndDice = board.getEndDiceFor(WHITE);
        ArrayList<Die> blackEndDice = board.getEndDiceFor(BLACK);

        if (getLegalSteps().size() == 0) { // Check if the game is over by a draw
            // This should be null because if the die was moved then an END
            //  step would be valid.
            assert locationOfDieInPlay == null;
            // Determine if the other player would have any legal moves
            currentTurn = currentTurn.otherTurn();
            boolean gameStale = getLegalSteps().size() == 0;
            currentTurn = currentTurn.otherTurn(); // Set the turn back
            if (gameStale) return true;
        }

        if (isPur)
            return whiteEndDice.size() == 7 || blackEndDice.size() == 7;
        else
            return whiteEndDice.size() > 0 || blackEndDice.size() > 0;

    }

    /**
     * @return Is the current turn 'player's Turn.
     * @author Andrew
     */
    public boolean isTurn(Player player) {
        if (player == BLACK && currentTurn == BLACK_TURN) return true;
        if (player == WHITE && currentTurn == WHITE_TURN) return true;
        return false;
    }

    /**
     * @return The result of the game if the game has finished
     * @author Zack, modified by Andrew
     */
    public Result getResult() {
        if (getCurrentTurn() != GAMEOVER)
            throw new IllegalStateException("Cannot determine the result of" +
                "a game if it is not over.");

        if (drawByRepetition) return Result.DRAW;

        // Works for both Pur and Contra
        if (board.getScore(WHITE) > board.getScore(BLACK)) return Result.WHITE_WIN;
        else if (board.getScore(BLACK) > board.getScore(WHITE)) return Result.BLACK_WIN;
        else return Result.DRAW;
    }

    /**
     * @return a cloned state
     */
    public State deepCopy() {
        State newState = new State(toEncoding());
        newState.locationOfDieInPlay = locationOfDieInPlay;
        newState.visitedLocations.addAll(visitedLocations);
        newState.tally = new Tally(tally);
        return newState;
    }

    /**
     * Returns a state as an placement string.
     *
     * @return a string that encodes the game state
     * @author Olivia, modified by Andrew and Zack
     */
    public String toEncoding() {
        char first = isPur?'P':'C';
        if ((currentTurn == GAMEOVER ? endTurn : currentTurn) == BLACK_TURN)
            first = (char)(first + 32);
        return first + board.toEncoding();
    }

    /**
     * @return the state represented as a string
     * @author Olivia, modified by Zack
     */
    @Override
    public String toString() {
        return "Game state with current player: " + getCurrentTurn()
                + ", and scores: WHITE - " + board.getScore(WHITE) + "; BLACK - " + board.getScore(BLACK) + ";";
    }

}
