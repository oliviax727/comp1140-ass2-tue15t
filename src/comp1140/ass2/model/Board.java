package comp1140.ass2.model;

public class Board {

    /**
     * Grid of pieces on board, with null for no die.
     * Note that the first index is the column (x-coordinate)
     * and the second is the row (y-coordinate).
     */
    private Die[][] pieces = new Die[7][7];

    // Board at the beginning of the game
    public static final String INITIAL_BOARD = "Wa1Wb1Wc1Wd1We1Wf1Wg1va7vb7vc7vd7ve7vf7vg7";

    // Create an initial board
    Board() { this(INITIAL_BOARD); }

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
        //TODO
    }

    /**
     * @param player the player that we are tallying the score for
     * @return The score calculated based off the current board.
     */
    public int getScore(Player player) {
        int score = 0;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (player == pieces[i][j].owner) {
                    score += pieces[i][j].getValueAt(Direction.UP);
                }
            }
        }
        return score;
    }

    /**
     * Prints the board - for debugging purposes.
     */
    public void printBoard() {
        System.out.println("_ _  _  _  _  _  _  _ _");
        for (int i = 0; i < 7; i++) {
            String printStr = "|";
            for (int j = 0; j < 7; j++) {
                if (pieces[i][j] != null) {
                    printStr += " " + pieces[i][j].toEncoding() + " ";
                }
            }
            System.out.println(printStr);
        }
        System.out.println("_ _  _  _  _  _  _  _ _");
    }

    /**
     * Returns a board as an encoding string.
     *
     * @return a character that encodes the Die object
     */
    public String toEncoding() {
        String encoding = "";
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (pieces[i][j] != null) {
                    encoding += pieces[i][j].toEncoding() + (char)(i+97) + "" + (j+1);
                }
            }
        }
        return encoding;
    }
}
