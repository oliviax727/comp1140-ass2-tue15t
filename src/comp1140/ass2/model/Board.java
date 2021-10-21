package comp1140.ass2.model;

import java.util.ArrayList;

import static comp1140.ass2.model.Player.BLACK;
import static comp1140.ass2.model.Player.WHITE;

/**
 * Store the state of a board in a Contra game
 * @author everyone
 */
@SuppressWarnings("StringConcatenationInLoop")
public class Board {

    /**
     * Grid of pieces on board, with null for no die.
     * Note that the first index is the column (x-coordinate)
     * and the second is the row (y-coordinate).
     */
    private final Die[][] pieces = new Die[7][7];

    /**
     * Constructor that creates an empty board.
     * This previously created an initial board, but this functionality was
     * moved to the static method initialBoard below for clarity.
     * @author Zack
     */
    public Board() {}

    /**
     * Create a board with the given dice placed on it. Note that this is NOT
     * a state string - it does not contain the initial character describing
     * the game type.
     *
     * @param dice the dice to add to the board.
     * @author Zack
     */
    public Board(String dice) {
        assert dice.length() % 3 == 0;
        for (int i = 0; i < dice.length(); i += 3) {
            assert State.isDieWellFormed(dice.substring(i, i+3));
            Die die = new Die(dice.charAt(i));
            Location loc = new Location(dice.substring(i+1, i+3));
            setPieceAt(loc, die);
        }
    }

    /**
     * Creates the initial board. This generates the board programmatically,
     * rather than relying on an encoding string so that we minimise use of
     * the encoding string in our program.
     * @return a board corresponding to the initial setup of the game
     * @author Zack
     */
    public static Board initialBoard () {
        Board board = new Board();
        for (int col = 0; col < 7; col++) {
            board.setPieceAt(new Location(col, 0), new Die(WHITE));
            board.setPieceAt(new Location(col, 6), new Die(BLACK));
        }
        return board;
    }

    /**
     * @param location Location on board
     * @return Piece at that location
     * @author Zack
     */
    public Die getPieceAt(Location location) {
        assert location.onBoard();
        return pieces[location.x][location.y];
    }

    /**
     * Sets piece at the given board location to the die.
     * @param location Location on board
     * @param piece A die
     * @author Zack
     */
    private void setPieceAt(Location location, Die piece) {
        pieces[location.x][location.y] = piece;
    }

    /**
     * Applies a step to the board. Note that this does not initiate a battle
     * (Contra game mode). This needs to be done separately.
     *
     * @param step the step to apply
     * @author Zack
     */
    public void makeStep(Step step) {

        if (step.getType() == Step.StepType.END)
            throw new IllegalArgumentException("Cannot make an end step on a Board object");

        if (getPieceAt(step.getStartLoc()) == null)
            throw new IllegalArgumentException("Cannot perform step " + step +
                    " as starting location is not occupied.");
        if (getPieceAt(step.getEndLoc()) != null)
            throw new IllegalArgumentException("Cannot perform step " + step +
                    " as ending location is occupied.");

        switch (step.getType()) {
            case TIP -> {
                Die die = getPieceAt(step.getStartLoc());
                setPieceAt(step.getEndLoc(), die);
                setPieceAt(step.getStartLoc(), null);
                die.tipTo(step.getDir());
            }
            case JUMP -> {
                if (getPieceAt(step.getMidLoc()) == null)
                    throw new IllegalArgumentException("Cannot perform step " +
                            step + " as the middle location is not occupied");
                Die die = getPieceAt(step.getStartLoc());
                setPieceAt(step.getEndLoc(), die);
                setPieceAt(step.getStartLoc(), null);
            }
        }

    }

    /**
     * Calculates the score for a given player (tally of values facing up that
     * have reached the end of the board).
     * @param player the player that we are tallying the score for
     * @return The score calculated based off the current board.
     * @author Olivia, modified by Zack
     */
    public int getScore(Player player) {
        int score = 0;
        for (Die die : getEndDiceFor(player))
            score += die.getValueAt(Direction.UP);
        return score;
    }

    /**
     * Gets a list of the dice for a particular player.
     * @param player the player to get the dice for
     * @return an ArrayList of the dice that the player has
     * @author Zack
     */
    public ArrayList<Die> getDiceFor(Player player) {

        ArrayList<Die> dice = new ArrayList<>();

        for (int col = 0; col < 7; col++) {
            for (int row = 0; row < 7; row++) {
                Die piece = getPieceAt(new Location(col, row));
                if (piece != null && piece.owner == player) dice.add(piece);
            }
        }

        return dice;
    }

    /**
     * Gets the dice which have reached the edge of the board for a specified
     * player.
     * @param player the player to get the end dice for
     * @return an ArrayList of the dice that the player has at the end
     * @author Zack
     */
    public ArrayList<Die> getEndDiceFor(Player player) {

        ArrayList<Die> dice = new ArrayList<>();

        for (int col = 0; col < 7; col++) {
            Location loc = new Location(col, player == WHITE ? 6 : 0);
            Die piece = getPieceAt(loc);
            if (piece != null && piece.owner == player) dice.add(piece);
        }

        return dice;
    }

    /**
     * Remove the die at a particular location
     * @param loc the location of the die to remove
     * @author Zack
     */
    public void removeDieAt(Location loc) {
        pieces[loc.x][loc.y] = null;
    }

    /**
     * Prints the board - for debugging purposes.
     * @param showValues true if the top-facing values of the dice should be
     *                   displayed, false if the char encoding should be
     *                   displayed
     * @author Olivia, modified by Zack
     */
    @SuppressWarnings("unused")
    public void printBoard(boolean showValues) {
        System.out.println("_ _  _  _  _  _  _  _ _");
        for (int row = 6; row >= 0; row--) {
            String printStr = "|";
            for (int col = 0; col < 7; col++) {
                if (pieces[col][row] != null) {
                    Die die = pieces[col][row];
                    if (showValues)
                        printStr += " " + die.getValueAt(Direction.UP) + " ";
                    else
                        printStr += " " + die.toEncoding() + " ";
                } else printStr += "   ";
            }
            printStr += "|";
            System.out.println(printStr);
        }
        System.out.println("_ _  _  _  _  _  _  _ _");
    }

    /**
     * Returns a board as an encoding string.
     *
     * @return a character that encodes the Die object
     * @author Olivia, modified by Andrew
     */
    public String toEncoding() {
        String encoding = "";
        for (int j = 0; j < 7; j++) {
            for (int i = 0; i < 7; i++) {
                if (pieces[i][j] != null) {
                    encoding += Character.toString(pieces[i][j].toEncoding()) + (char)(i+97) + "" + (j+1);
                }
            }
        }
        return encoding;
    }
}
