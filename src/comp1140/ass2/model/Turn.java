package comp1140.ass2.model;

// Represents the current turn.
public enum Turn {
    WHITE_TURN,
    BLACK_TURN,
    GAMEOVER;

    Turn otherTurn() {
        return (this == WHITE_TURN) ? BLACK_TURN : WHITE_TURN;
    }
}
