package comp1140.ass2.model;

import java.util.List;

public class Move {
    // List of steps comprising the move
    private List<Step> steps;

    // Constructor given a list of steps
    Move(Step[] steps) {}

    /**
     * @return List of steps
     */
    public Step[] getSteps() {
        return null;
    }

    // Creates a move based on a decoding string
    public static Move decode(String encoding) {
        //TODO Move Decoding
        return null;
    }

    // Returns a move as an encoding string
    public static String encode(Move move) {
        //TODO Move Encoding
        return "";
    }
}