package comp1140.ass2.model;

// Represents the Black and White players of the game.
public enum Player {
    BLACK,
    WHITE;
    Player otherPlayer() { return (this == BLACK) ? WHITE : BLACK; }

    @Override
    public String toString() { return (this == BLACK) ? "WHITE" : "BLACK"; }
}
