package comp1140.ass2.model;

/**
 * Represents a game result.
 * @author Zack and Andrew
 */
public enum Result {
    WHITE_WIN(1),
    BLACK_WIN(2),
    DRAW(3);

    // The number that corresponds to this Result, based on the specifications
    public int number;

    /**
     * Constructs a result object based on a number to be used
     * @param number the number that should be used
     * @author Zack
     */
    Result(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return switch (this) {
            case BLACK_WIN -> "Black is Victorious!";
            case WHITE_WIN -> "White is Victorious!";
            case DRAW -> "The Game is a Draw.";
        };
    }
}
