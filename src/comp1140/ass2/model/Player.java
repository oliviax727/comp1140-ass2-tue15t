package comp1140.ass2.model;

import static comp1140.ass2.model.Turn.BLACK_TURN;
import static comp1140.ass2.model.Turn.WHITE_TURN;

/**
 * Represents the Black and White players of the game.
 * @author everyone
 */
public enum Player {
    BLACK,
    WHITE;

    /**
     * @return the other player that isn't the one calling
     * @author Olivia
     */
    @SuppressWarnings("unused")
    public Player otherPlayer() { return (this == BLACK) ? WHITE : BLACK; }

    /**
     * @param turn The given turn
     * @return The player corresponding to the result
     * @author Andrew, moved here by Zack
     */
    public static Player toPlayer(Turn turn) {
        if (turn == WHITE_TURN) return WHITE;
        if (turn == BLACK_TURN) return BLACK;
        return null;
    }

    /**
     * @param result The given turn
     * @return The player corresponding to the result
     * @author Andrew, moved here by Zack
     */
    public static Player toPlayer(Result result) {
        if (result == Result.WHITE_WIN) return WHITE;
        if (result == Result.BLACK_WIN) return BLACK;
        return null;
    }

    /**
     * @return the player represented as a string
     * @author Zack
     */
    @Override
    public String toString() { return (this == BLACK) ? "BLACK" : "WHITE"; }

    public String toNotCapsString() { return (this == BLACK) ? "Black" : "White"; }
}
