package comp1140.ass2.model;

// Represents the Black and White players of the game.
public enum Player {
    BLACK,
    WHITE;
    Player otherPlayer() {
        if (this == Player.BLACK) {
            return Player.WHITE;
        } else {
            return Player.BLACK;
        }
    }
}
