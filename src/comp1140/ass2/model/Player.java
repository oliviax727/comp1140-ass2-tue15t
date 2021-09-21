package comp1140.ass2.model;

// Represents the Black and White players of the game.
public enum Player {
    BLACK,
    WHITE;

    /**
     * @return the other player that isn't the one calling
     */
    Player otherPlayer() { return (this == BLACK) ? WHITE : BLACK; }

    /**
     * @return the player represented as a string
     */
    @Override
    public String toString() { return (this == BLACK) ? "BLACK" : "WHITE"; }
}
