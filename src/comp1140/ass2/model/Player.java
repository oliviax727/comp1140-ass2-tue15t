package comp1140.ass2.model;

// Represents the Black and White players of the game.
public enum Player {
    BLACK,
    WHITE;

    /**
     * @return the other player that isn't the one calling
     * @author Olivia
     */
    Player otherPlayer() { return (this == BLACK) ? WHITE : BLACK; }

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
}
