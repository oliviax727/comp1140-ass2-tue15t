package comp1140.ass2.model;

/**
 * Represents the current turn.
 * @author Zack
 */
public enum Turn {
    WHITE_TURN,
    BLACK_TURN,
    GAMEOVER;

    /**
     * @return the turn corresponding to the other player
     * @author Zack
     */
    Turn otherTurn() {
        assert this != GAMEOVER;
        return (this == WHITE_TURN) ? BLACK_TURN : WHITE_TURN;
    }
}
