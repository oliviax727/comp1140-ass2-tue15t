package comp1140.ass2.model;

import java.util.ArrayList;
import java.util.List;

public class Move {
    // List of steps comprising the move
    private List<Step> steps = new ArrayList<>();

    // Constructor given a list of steps
    Move(Step[] steps) {}

    // Creates a move based on a decoding string
    Move(String encoding) {
        // TODO Move Decoding (Olivia)
        // This should probably call the above constructor
        // Also, remember to include the end step. This is important for the UI.
    }

    /**
     * @return List of steps
     */
    public Step getStep(int index) {
        return steps.get(index);
    }

    public int getMoveLength() {
        return steps.size();
    }

    public void addStep(Step step) {
        steps.add(step);
    }

    // Returns a move as an encoding string
    public String toEncoding() {
        // TODO Move Encoding (Olivia)
        return "";
    }
}