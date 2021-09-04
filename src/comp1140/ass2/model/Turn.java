package comp1140.ass2.model;

// Represents the current turn.
public enum Turn {
    WHITE_TURN,
    BLACK_TURN,
    GAMEOVER;

    Turn otherTurn() {
        if (this == WHITE_TURN) {
            return BLACK_TURN;
        } else {
            return WHITE_TURN;
        }
    }
}
